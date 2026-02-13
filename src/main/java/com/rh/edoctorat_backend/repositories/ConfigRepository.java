package com.rh.edoctorat_backend.repositories;

import com.rh.edoctorat_backend.models.Config;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConfigRepository extends JpaRepository<Config, Long> {
    Config findFirstByOrderByIdAsc(); // Gets the first config row
}