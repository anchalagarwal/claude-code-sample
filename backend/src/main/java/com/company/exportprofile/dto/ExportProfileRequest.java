package com.company.exportprofile.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class ExportProfileRequest {

    @NotBlank
    private String name;

    private String description;

    @NotBlank
    private String sheetName;

    @NotBlank
    private String fileNamePattern;

    @Valid
    private List<ColumnMappingDto> columnMappings = new ArrayList<>();
}
