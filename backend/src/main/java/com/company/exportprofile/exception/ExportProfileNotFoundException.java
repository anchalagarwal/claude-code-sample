package com.company.exportprofile.exception;

public class ExportProfileNotFoundException extends RuntimeException {

    public ExportProfileNotFoundException(Long id) {
        super("Export profile not found with id: " + id);
    }
}
