package com.rh.edoctorat_backend.repositories;

import com.rh.edoctorat_backend.models.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GroupRepository extends JpaRepository<Group, Long> {
    
    
    @Query(value = "SELECT id FROM auth_group WHERE name = :name", nativeQuery = true)
    Long findIdByName(@Param("name") String name);

    Optional<Group> findByName(String directeurScolarite);
}
