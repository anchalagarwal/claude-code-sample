package com.company.exportprofile.repository;

import com.company.exportprofile.entity.ExportProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExportProfileRepository extends JpaRepository<ExportProfile, Long> {

    @Query("SELECT e FROM ExportProfile e ORDER BY e.createdAt DESC")
    List<ExportProfile> findAllOrderByCreatedAtDesc();

    @Query("SELECT e FROM ExportProfile e LEFT JOIN FETCH e.columnMappings WHERE e.id = :id")
    Optional<ExportProfile> findByIdWithMappings(Long id);

    boolean existsByName(String name);
}
