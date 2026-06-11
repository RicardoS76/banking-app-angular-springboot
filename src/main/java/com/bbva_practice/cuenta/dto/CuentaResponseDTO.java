package com.bbva_practice.cuenta.dto;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class CuentaResponseDTO {

    private Long id;
    private String numeroCuenta;
    private String titular;
    private BigDecimal saldo;
    private LocalDateTime fechaCreacion;
    private Boolean activa;
}