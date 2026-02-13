package com.rh.edoctorat_backend.services;

import com.rh.edoctorat_backend.dtos.PreRegistrationDTO;
import com.rh.edoctorat_backend.dtos.RegistrationDTO;
import com.rh.edoctorat_backend.exceptions.exceptionEmail;
import com.rh.edoctorat_backend.models.Candidat;
import com.rh.edoctorat_backend.models.User;
import com.rh.edoctorat_backend.models.VerificationToken;
import com.rh.edoctorat_backend.repositories.CandidatRepository;
import com.rh.edoctorat_backend.repositories.GroupRepository;
import com.rh.edoctorat_backend.repositories.UserRepository;
import com.rh.edoctorat_backend.repositories.VerificationTokenRepository;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@Transactional
public class RegistrationService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private VerificationTokenRepository tokenRepository;

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private CandidatRepository candidatRepository;

    @Autowired
    private GroupRepository groupRepository;

    // ------------------   pre-register user ------------------------------
        public void preRegister(PreRegistrationDTO dto) {
            if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
                throw new exceptionEmail.EmailAlreadyExistsException();
            }

            User user = new User();
            user.setEmail(dto.getEmail());
            user.setUsername(dto.getEmail());
            user.setFirstName(dto.getNom());
            user.setLastName(dto.getPrenom());
            userRepository.save(user);

            String token = generateVerificationToken();
            createVerificationToken(user, token);

            sendVerificationEmail(dto.getEmail(), token, dto.getOrigin());
        }

    // ------------------  verifier token si expire ou non ------------------------------

        public PreRegistrationDTO verifyToken(String token) {
          VerificationToken verificationToken = tokenRepository.findByToken(token)
              .orElseThrow(() -> new exceptionEmail.InvalidTokenException());

          if (verificationToken.getExpiryDate().isBefore(LocalDateTime.now())) {
              User user = verificationToken.getUser();
              if (!user.isActive()) {
                  userRepository.deleteById(user.getId());
              }
              tokenRepository.deleteById(verificationToken.getId());
          }

          User user = verificationToken.getUser();

          return mapToPreRegistrationDTO(user);
        }

    // ------------------  add user and delete token ------------------------------
        public void registerUser(RegistrationDTO dto) {

            VerificationToken verificationToken = tokenRepository.findByToken(dto.getToken())
                .orElseThrow(() -> new exceptionEmail.InvalidTokenException());

            // initialise fields of user
            User user = verificationToken.getUser();

            user.setPassword(passwordEncoder.encode(dto.getPassword()));
            user.setActive(true);
            user.setAddress(dto.getAdresse());
            user.setPhoneNumber(dto.getTelephone());
            user = userRepository.save(user);

            // initialise fields of candidat
            Candidat candidat = new Candidat();
            candidat.setAdresse(dto.getAdresse());
            candidat.setCin(dto.getCin());
            candidat.setCne(dto.getCne());
            candidat.setDateDeNaissance(dto.getDateDeNaissance().toString());
            candidat.setNomCandidatAr(dto.getNomCandidatAr());
            candidat.setPrenomCandidatAr(dto.getPrenomCandidatAr());
            candidat.setPays(dto.getPays());
            candidat.setSexe(dto.getSexe());
            candidat.setTelCandidat(dto.getTelephone());
            candidat.setVilleDeNaissance(dto.getVilleDeNaissance());
            candidat.setVilleDeNaissanceAr(dto.getVilleDeNaissanceAr());
            candidat.setVille(dto.getVille());
            candidat.setAcademie("");
            candidat.setEtatDossier(0);
            candidat.setPathCv("");
            candidat.setPathPhoto("");
            candidat.setSituation_familiale(dto.getSituationFamiliale());
            candidat.setTypeDeHandicape(dto.getTypeDehandicape());
            candidat.setFonctionnaire("oui");
            candidat.setAcademie(null);
            candidat.setResidence(dto.getVille());
            candidat.setUser(user);
            candidatRepository.save(candidat);


            // add user group
            Long userid = user.getId();
            Long candidatGroupId = groupRepository.findIdByName("candidat");

            userRepository.addUserToGroup(userid, candidatGroupId);


            tokenRepository.deleteById(verificationToken.getId());
        }


    // ------------------  save token  ------------------------------
      private void createVerificationToken(User user, String token) {
          VerificationToken verificationToken = new VerificationToken();
          verificationToken.setUser(user);
          verificationToken.setToken(token);
          verificationToken.setExpiryDate(LocalDateTime.now().plusMinutes(30));
          tokenRepository.save(verificationToken);
      }

    // ------------------  send email ------------------------------
      private void sendVerificationEmail(String email, String token, String origin) {
          String url = origin + "?token=" + token;

          String htmlMessage = "<!DOCTYPE html>\n" +
                  "<html>" +
                  "<head>" +
                  "    <meta charset=\"UTF-8\">" +
                  "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">" +
                  "    <title>Email Verification</title>" +
                  "    <style>" +
                  "        body {" +
                  "            margin: 0;" +
                  "            padding: 20px;" +
                  "            background-color: #f9f9f9;" +
                  "            font-family: Arial, sans-serif;" +
                  "            text-align: center;" +
                  "        }" +
                  "        .container {" +
                  "            max-width: 600px;" +
                  "            margin: auto;" +
                  "            background: #ffffff;" +
                  "            padding: 25px;" +
                  "            border-radius: 10px;" +
                  "            box-shadow: 0px 4px 10px rgba(0, 0, 0, 0.1);" +
                  "        }" +
                  "        h2 {" +
                  "            color: #333;" +
                  "            margin-bottom: 15px;" +
                  "        }" +
                  "        p {" +
                  "            color: #555;" +
                  "            font-size: 16px;" +
                  "            line-height: 1.5;" +
                  "            margin-bottom: 20px;" +
                  "        }" +
                  "        .button {" +
                  "            display: inline-block;" +
                  "            padding: 14px 28px;" +
                  "            background-color: #007BFF;" +
                  "            color: #ffffff;" +
                  "            text-decoration: none;" +
                  "            font-size: 16px;" +
                  "            font-weight: bold;" +
                  "            border-radius: 6px;" +
                  "            transition: background 0.3s ease;" +
                  "        }" +
                  "        .button:hover {" +
                  "            background-color: #0056b3;" +
                  "        }" +
                  "        .footer {" +
                  "            margin-top: 25px;" +
                  "            font-size: 12px;" +
                  "            color: #777;" +
                  "        }" +
                  "    </style>" +
                  "</head>" +
                  "<body>" +
                  "    <div class=\"container\">" +
                  "        <h2>Email Verification</h2>" +
                  "        <p>Thank you for signing up! Please verify your email address by clicking the button below:</p>" +
                  "        <a href=\"" + url + "\" class=\"button\">Verify Email</a>" +
                  "        <p class=\"footer\">If the button doesn't work, copy and paste this link into your browser:</p>" +
                  "        <p class=\"footer\">" + url + "</p>" +
                  "    </div>" +
                  "</body>" +
                  "</html>";

          MimeMessage mimeMessage = mailSender.createMimeMessage();
          try {
              MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");
              helper.setTo(email);
              helper.setSubject("Email Verification");
              helper.setText(htmlMessage, true);
              mailSender.send(mimeMessage);
          } catch (MessagingException e) {
              throw new RuntimeException("Failed to send verification email", e);
          }
      }

    //  ------------------  generate token ------------------------------

      private String generateVerificationToken() {
          return UUID.randomUUID().toString();
      }


    // ------------------  map to preRegistrationDTO ------------------------------

      private PreRegistrationDTO mapToPreRegistrationDTO(User user) {
        PreRegistrationDTO dto = new PreRegistrationDTO();
        dto.setEmail(user.getEmail());
        dto.setNom(user.getFirstName());
        dto.setPrenom(user.getLastName());
        return dto;
      }
}