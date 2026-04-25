package com.company.exportprofile.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "EXPORT_PROFILES")
@Getter
@Setter
@NoArgsConstructor
public class ExportProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "NAME", nullable = false, length = 255)
    private String name;

    @Column(name = "DESCRIPTION", length = 1000)
    private String description;

    @Column(name = "SHEET_NAME", nullable = false, length = 100)
    private String sheetName;

    @Column(name = "FILE_NAME_PATTERN", nullable = false, length = 255)
    private String fileNamePattern;

    @CreationTimestamp
    @Column(name = "CREATED_AT", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "UPDATED_AT", nullable = false)
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "exportProfile", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @OrderBy("displayOrder ASC, excelColumnIndex ASC")
    private List<ColumnMapping> columnMappings = new ArrayList<>();

    public void addColumnMapping(ColumnMapping mapping) {
        mapping.setExportProfile(this);
        columnMappings.add(mapping);
    }

    public void clearColumnMappings() {
        columnMappings.forEach(m -> m.setExportProfile(null));
        columnMappings.clear();
    }
}
