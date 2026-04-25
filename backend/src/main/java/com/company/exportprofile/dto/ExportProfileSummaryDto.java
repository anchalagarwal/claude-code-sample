package com.company.exportprofile.dto;

import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.time.LocalDateTime;

@Value
@Builder
@Jacksonized
public class ExportProfileSummaryDto {

    Long id;
    String name;
    String description;
    String sheetName;
    String fileNamePattern;
    int mappingCount;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
}
