package com.bbva_practice.cuenta.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class CuentaRequestDTO {

    @NotBlank(message = "El número de cuenta es obligatorio")
    private String numeroCuenta;

    @NotBlank(message = "El titular es obligatorio")
    private String titular;

    @NotNull(message = "El saldo inicial es obligatorio")
    @Positive(message = "El saldo inicial debe ser mayor a cero")
    private BigDecimal saldo;

    CuentaRequestDTO(String nuemeroCuenta, String titular) {
        this.numeroCuenta = nuemeroCuenta;
        this.titular = titular;

    }
}