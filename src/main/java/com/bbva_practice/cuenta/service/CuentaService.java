package com.bbva_practice.cuenta.service;

import com.bbva_practice.cuenta.dto.CuentaRequestDTO;
import com.bbva_practice.cuenta.dto.CuentaResponseDTO;
import com.bbva_practice.cuenta.entity.Cuenta;
import com.bbva_practice.cuenta.exception.CuentaInactivaException;
import com.bbva_practice.cuenta.exception.CuentaNotFoundException;
import com.bbva_practice.cuenta.exception.CuentaYaExisteException;
import com.bbva_practice.cuenta.exception.SaldoInsuficienteException;
import com.bbva_practice.cuenta.repository.CuentaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CuentaService {

    private final CuentaRepository cuentaRepository;

    @Transactional
    public CuentaResponseDTO crear(CuentaRequestDTO request) {
        if (cuentaRepository.existsByNumeroCuenta(request.getNumeroCuenta())) {
            throw new CuentaYaExisteException("El número de cuenta ya existe: " + request.getNumeroCuenta());
        }

        Cuenta cuenta = Cuenta.builder()
                .numeroCuenta(request.getNumeroCuenta())
                .titular(request.getTitular())
                .saldo(request.getSaldo())
                .build();

        Cuenta guardada = cuentaRepository.save(cuenta);
        return toResponseDTO(guardada);
    }

    @Transactional(readOnly = true)
    public CuentaResponseDTO buscarPorNumeroCuenta(String numeroCuenta) {
        Cuenta cuenta = cuentaRepository.findByNumeroCuenta(numeroCuenta)
                .orElseThrow(() -> new CuentaNotFoundException("Cuenta no encontrada: " + numeroCuenta));
        return toResponseDTO(cuenta);
    }

    @Transactional
    public CuentaResponseDTO depositar(String numeroCuenta, BigDecimal monto) {
        Cuenta cuenta = cuentaRepository.findByNumeroCuenta(numeroCuenta)
                .orElseThrow(() -> new CuentaNotFoundException("Cuenta no encontrada: " + numeroCuenta));

        if (!cuenta.getActiva()) {
            throw new CuentaInactivaException("La cuenta está inactiva: " + numeroCuenta);
        }

        cuenta.setSaldo(cuenta.getSaldo().add(monto));
        Cuenta actualizada = cuentaRepository.save(cuenta);
        return toResponseDTO(actualizada);
    }

    @Transactional
    public CuentaResponseDTO retirar(String numeroCuenta, BigDecimal monto) {
        Cuenta cuenta = cuentaRepository.findByNumeroCuenta(numeroCuenta)
                .orElseThrow(() -> new CuentaNotFoundException("Cuenta no encontrada: " + numeroCuenta));

        if (!cuenta.getActiva()) {
            throw new CuentaInactivaException("La cuenta está inactiva: " + numeroCuenta);
        }

        if (cuenta.getSaldo().compareTo(monto) < 0) {
            throw new SaldoInsuficienteException("Saldo insuficiente. Saldo actual: " + cuenta.getSaldo());
        }

        cuenta.setSaldo(cuenta.getSaldo().subtract(monto));
        Cuenta actualizada = cuentaRepository.save(cuenta);
        return toResponseDTO(actualizada);
    }

    @Transactional
    public void desactivar(String numeroCuenta) {
        Cuenta cuenta = cuentaRepository.findByNumeroCuenta(numeroCuenta)
                .orElseThrow(() -> new CuentaNotFoundException("Cuenta no encontrada: " + numeroCuenta));

        cuenta.setActiva(false);
        cuentaRepository.save(cuenta);
    }

    @Transactional
    public void activar(String numeroCuenta) {
        Cuenta cuenta = cuentaRepository.findByNumeroCuenta(numeroCuenta)
                .orElseThrow(() -> new CuentaNotFoundException("Cuenta no encontrada: " + numeroCuenta));
        cuenta.setActiva(true);
        cuentaRepository.save(cuenta);
    }

    private CuentaResponseDTO toResponseDTO(Cuenta cuenta) {
        return CuentaResponseDTO.builder()
                .id(cuenta.getId())
                .numeroCuenta(cuenta.getNumeroCuenta())
                .titular(cuenta.getTitular())
                .saldo(cuenta.getSaldo())
                .fechaCreacion(cuenta.getFechaCreacion())
                .activa(cuenta.getActiva())
                .build();
    }

}