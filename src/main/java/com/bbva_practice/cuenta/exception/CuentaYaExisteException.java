package com.bbva_practice.cuenta.exception;

public class CuentaYaExisteException extends RuntimeException {

    public CuentaYaExisteException(String message) {
        super(message);
    }
}