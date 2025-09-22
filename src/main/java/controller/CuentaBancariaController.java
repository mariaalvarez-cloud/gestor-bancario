package com.gestorbancario.controller;

import com.gestorbancario.dto.CuentaBancariaDTO;
import com.gestorbancario.entity.CuentaBancaria;
import com.gestorbancario.service.CuentaBancariaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cuentas")
public class CuentaBancariaController {

    private final CuentaBancariaService service;

    public CuentaBancariaController(CuentaBancariaService service) {
        this.service = service;
    }

    @PostMapping
    public CuentaBancaria crear(@RequestBody CuentaBancariaDTO dto) { return service.crearCuenta(dto); }

    @GetMapping
    public List<CuentaBancaria> listar() { return service.listarCuentas(); }

    @GetMapping("/{id}/saldo")
    public Double saldo(@PathVariable Long id) { return service.consultarSaldo(id); }
}
