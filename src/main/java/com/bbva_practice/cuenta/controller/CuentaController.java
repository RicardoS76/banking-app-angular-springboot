package com.bbva_practice.cuenta.controller;

import com.bbva_practice.cuenta.dto.CuentaRequestDTO;
import com.bbva_practice.cuenta.dto.CuentaResponseDTO;
import com.bbva_practice.cuenta.service.CuentaService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@RestController
@RequestMapping("/api/cuentas")
@RequiredArgsConstructor
public class CuentaController {

    private final CuentaService cuentaService;

    @PostMapping
    public ResponseEntity<CuentaResponseDTO> crear(@Valid @RequestBody CuentaRequestDTO request) {
        CuentaResponseDTO response = cuentaService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{numeroCuenta}")
    public ResponseEntity<CuentaResponseDTO> buscar(@PathVariable String numeroCuenta) {
        CuentaResponseDTO response = cuentaService.buscarPorNumeroCuenta(numeroCuenta);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{numeroCuenta}/depositar")
    public ResponseEntity<CuentaResponseDTO> depositar(
            @PathVariable String numeroCuenta,
            @RequestParam @Positive BigDecimal monto) {
        CuentaResponseDTO response = cuentaService.depositar(numeroCuenta, monto);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{numeroCuenta}/retirar")
    public ResponseEntity<CuentaResponseDTO> retirar(
            @PathVariable String numeroCuenta,
            @RequestParam @Positive BigDecimal monto) {
        CuentaResponseDTO response = cuentaService.retirar(numeroCuenta, monto);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{numeroCuenta}")
    public ResponseEntity<Void> desactivar(@PathVariable String numeroCuenta) {
        cuentaService.desactivar(numeroCuenta);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{numeroCuenta}/activar")
    public ResponseEntity<Void> activar(@PathVariable String numeroCuenta) {
        cuentaService.activar(numeroCuenta);
        return ResponseEntity.noContent().build();
    }
}