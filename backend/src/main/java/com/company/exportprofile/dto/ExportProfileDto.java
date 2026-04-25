package com.company.exportprofile.dto;

import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.time.LocalDateTime;
import java.util.List;

@Value
@Builder
@Jacksonized
public class ExportProfileDto {

    Long id;
    String name;
    String description;
    String sheetName;
    String fileNamePattern;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
    List<ColumnMappingDto> columnMappings;
}
