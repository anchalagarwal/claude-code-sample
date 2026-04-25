˚˚˚package com.company.exportprofile.dto;

import com.fasterxml.jackson.annotation.JsonRawValue;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

@Value
@Builder
@Jacksonized
public class ColumnMappingDto {

    Long id;

    @NotNull
    @Min(0)
    Integer excelColumnIndex;

    @NotBlank
    String excelColumnHeader;

    @NotBlank
    String dbFunctionName;

    @JsonRawValue
    String dbFunctionParams;

    @NotNull
    Integer displayOrder;
}
