package com.rh.edoctorat_backend.services;

import com.rh.edoctorat_backend.dtos.CandidatDTO;
import com.rh.edoctorat_backend.mappers.CandidatMapper;
import com.rh.edoctorat_backend.models.Candidat;
import com.rh.edoctorat_backend.models.User;
import com.rh.edoctorat_backend.repositories.CandidatRepository;
import com.rh.edoctorat_backend.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Iterator;
import java.util.UUID;

@Service
public class CandidatService {

    @Autowired
    private CandidatRepository candidatRepository;

    @Autowired
    private CandidatMapper candidatMapper;

    @Autowired
    private UserRepository userRepository;

    private final String uploadDir = "uploads/candidates/images";


    public CandidatDTO getCandidatInfo(Long userId) {
        Candidat candidat = candidatRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Candidat not found"));
        return candidatMapper.toDto(candidat);
    }

    public CandidatDTO getCandidatProfile(Long id) {
        Candidat candidat = candidatRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidat not found"));
        return candidatMapper.toDto(candidat);
    }

    public CandidatDTO updateCandidatInfo(MultipartHttpServletRequest request, Long userId) throws IOException {
        CandidatDTO candidatDTO = extractFormData(request);

        handleFileUploads(request, candidatDTO);

        return updateCandidatEntity(candidatDTO, userId);
    }

    private CandidatDTO extractFormData(MultipartHttpServletRequest request) {
        CandidatDTO candidatDTO = new CandidatDTO();
        candidatDTO.setNom(request.getParameter("nom"));
        candidatDTO.setPrenom(request.getParameter("prenom"));
        candidatDTO.setCne(request.getParameter("cne"));
        candidatDTO.setPays(request.getParameter("pays"));
        candidatDTO.setEmail(request.getParameter("mailCandidat"));
        candidatDTO.setCin(request.getParameter("cin"));
        candidatDTO.setNomCandidatAr(request.getParameter("nomCandidatAr"));
        candidatDTO.setPrenomCandidatAr(request.getParameter("prenomCandidatAr"));
        candidatDTO.setAdresse(request.getParameter("adresse"));
        candidatDTO.setAdresseAr(request.getParameter("adresseAr"));
        candidatDTO.setSexe(request.getParameter("sexe"));
        candidatDTO.setVilleDeNaissance(request.getParameter("villeDeNaissance"));
        candidatDTO.setVilleDeNaissanceAr(request.getParameter("villeDeNaissanceAr"));
        candidatDTO.setVille(request.getParameter("ville"));
        candidatDTO.setDateDeNaissance(request.getParameter("dateDeNaissance"));
        candidatDTO.setAcademie(request.getParameter("academie"));
        candidatDTO.setTelCandidat(request.getParameter("telCandidat"));
        candidatDTO.setSituation_familiale(request.getParameter("situation_familiale"));
        candidatDTO.setFonctionnaire(request.getParameter("fonctionnaire"));

        return candidatDTO;
    }

    private void handleFileUploads(MultipartHttpServletRequest request, CandidatDTO candidatDTO) throws IOException {
        System.out.println("Starting file upload handling...");

        Iterator<String> fileNames = request.getFileNames();
        while (fileNames.hasNext()) {
            String fileName = fileNames.next();
            System.out.println("Processing file with name: " + fileName);

            MultipartFile file = request.getFile(fileName);
            if (file != null && !file.isEmpty()) {
                // Get the original filename
                String originalFilename = file.getOriginalFilename();

                // Sanitize the filename to remove invalid characters
                String sanitizedFilename = sanitizeFilename(originalFilename);

                // Construct the full path
                String fullPath = "/" + uploadDir + "/" + sanitizedFilename;

                // Ensure the upload directory exists
                File directory = new File(uploadDir);
                if (!directory.exists()) {
                    System.out.println("Creating directory: " + uploadDir);
                    directory.mkdirs();
                }

                // Save the file to the specified path
                Path path = Paths.get(uploadDir, sanitizedFilename);
                Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
                System.out.println("File saved to: " + path.toString());

                // Set the appropriate path in the DTO based on the file type
                if (fileName.toLowerCase().contains("cv")) {
                    candidatDTO.setPathCv(fullPath);
                    System.out.println("CV path set to: " + fullPath);
                } else if (fileName.toLowerCase().contains("photo") ||
                        fileName.toLowerCase().contains("image") ||
                        fileName.toLowerCase().contains("picture")) {
                    candidatDTO.setPathPhoto(fullPath);
                    System.out.println("Photo path set to: " + fullPath);
                } else {
                    System.out.println("WARNING: Unrecognized file type: " + fileName);
                }
            } else {
                System.out.println("File is null or empty for: " + fileName);
            }
        }
    }

    /**
     * Sanitizes the filename by removing invalid characters.
     *
     * @param filename The original filename.
     * @return The sanitized filename.
     */
    private String sanitizeFilename(String filename) {
        if (filename == null) {
            return "file";
        }
        // Replace invalid characters with underscores
        return filename.replaceAll("[^a-zA-Z0-9.-]", "_");
    }

    private CandidatDTO updateCandidatEntity(CandidatDTO candidatDTO, Long userId) {
        Candidat candidat = candidatRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Candidat not found"));

        candidatDTO.setId(candidat.getId());

        User user = candidat.getUser();
        user.setFirstName(candidatDTO.getNom());
        user.setLastName(candidatDTO.getPrenom());
        user.setEmail(candidatDTO.getEmail());
        userRepository.save(user);


        Candidat updatedCandidat = candidatMapper.toEntity(candidatDTO);
        updatedCandidat.setUser(user);

        if (candidatDTO.getPathCv() == null) {
            updatedCandidat.setPathCv(candidat.getPathCv());
        }
        if (candidatDTO.getPathPhoto() == null) {
            updatedCandidat.setPathPhoto(candidat.getPathPhoto());
        }

        Candidat savedCandidat = candidatRepository.save(updatedCandidat);
        return candidatMapper.toDto(savedCandidat);
    }
}