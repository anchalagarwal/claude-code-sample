package com.company.exportprofile.exception;

public class OracleFunctionException extends RuntimeException {

    public OracleFunctionException(String functionName, String message, Throwable cause) {
        super("Oracle function '" + functionName + "' failed: " + message, cause);
    }
}
