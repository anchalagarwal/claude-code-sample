package com.company.exportprofile.repository;

import com.company.exportprofile.entity.ColumnMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ColumnMappingRepository extends JpaRepository<ColumnMapping, Long> {

    List<ColumnMapping> findByExportProfileIdOrderByDisplayOrderAscExcelColumnIndexAsc(Long profileId);

    Optional<ColumnMapping> findByIdAndExportProfileId(Long id, Long profileId);

    boolean existsByExportProfileIdAndExcelColumnIndex(Long profileId, Integer columnIndex);
}
