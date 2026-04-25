package com.company.exportprofile.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
    name = "COLUMN_MAPPINGS",
    uniqueConstraints = @UniqueConstraint(
        name = "uq_cm_profile_col",
        columnNames = {"EXPORT_PROFILE_ID", "EXCEL_COLUMN_INDEX"}
    )
)
@Getter
@Setter
@NoArgsConstructor
public class ColumnMapping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "EXPORT_PROFILE_ID", nullable = false)
    private ExportProfile exportProfile;

    @Column(name = "EXCEL_COLUMN_INDEX", nullable = false)
    private Integer excelColumnIndex;

    @Column(name = "EXCEL_COLUMN_HEADER", nullable = false, length = 255)
    private String excelColumnHeader;

    @Column(name = "DB_FUNCTION_NAME", nullable = false, length = 255)
    private String dbFunctionName;

    @Lob
    @Column(name = "DB_FUNCTION_PARAMS", columnDefinition = "CLOB")
    private String dbFunctionParams;

    @Column(name = "DISPLAY_ORDER", nullable = false)
    private Integer displayOrder = 0;
}
