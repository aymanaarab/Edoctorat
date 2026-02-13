package com.rh.edoctorat_backend.repositories;

import com.rh.edoctorat_backend.models.Etablissement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EtablissementRepository extends JpaRepository<Etablissement, Long> {

    Optional<Etablissement> findByNomEtablissement(String cin);
}
