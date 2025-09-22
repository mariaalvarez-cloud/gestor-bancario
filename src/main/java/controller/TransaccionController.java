package com.gestorbancario.controller;

import com.gestorbancario.dto.TransaccionDTO;
import com.gestorbancario.entity.Transaccion;
import com.gestorbancario.service.TransaccionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transacciones")
public class TransaccionController {

    private final TransaccionService service;

    public TransaccionController(TransaccionService service) {
        this.service = service;
    }

    @PostMapping
    public Transaccion realizar(@RequestBody TransaccionDTO dto) {
        return service.realizarTransaccion(dto);
    }

    @GetMapping
    public List<Transaccion> listar() { return service.listarTransacciones(); }
}
