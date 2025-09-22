package com.gestorbancario.service;

import com.gestorbancario.dto.TransaccionDTO;
import com.gestorbancario.entity.CuentaBancaria;
import com.gestorbancario.entity.Transaccion;
import com.gestorbancario.exception.ResourceNotFoundException;
import com.gestorbancario.repository.CuentaBancariaRepository;
import com.gestorbancario.repository.TransaccionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransaccionService {

    private final TransaccionRepository transaccionRepo;
    private final CuentaBancariaRepository cuentaRepo;

    public TransaccionService(TransaccionRepository transaccionRepo, CuentaBancariaRepository cuentaRepo) {
        this.transaccionRepo = transaccionRepo;
        this.cuentaRepo = cuentaRepo;
    }

    public Transaccion realizarTransaccion(TransaccionDTO dto) {
        CuentaBancaria cuenta = cuentaRepo.findById(dto.getCuentaId())
                .orElseThrow(() -> new ResourceNotFoundException("Cuenta no encontrada"));

        if (dto.getTipo().equalsIgnoreCase("RETIRO") && cuenta.getSaldo() < dto.getMonto()) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }

        if (dto.getTipo().equalsIgnoreCase("RETIRO")) {
            cuenta.setSaldo(cuenta.getSaldo() - dto.getMonto());
        } else if (dto.getTipo().equalsIgnoreCase("DEPOSITO")) {
            cuenta.setSaldo(cuenta.getSaldo() + dto.getMonto());
        } else {
            throw new IllegalArgumentException("Tipo de transaccion invalido");
        }

        Transaccion t = new Transaccion();
        t.setCuenta(cuenta);
        t.setMonto(dto.getMonto());
        t.setTipo(dto.getTipo().toUpperCase());
        t.setFecha(LocalDateTime.now());

        cuentaRepo.save(cuenta);
        return transaccionRepo.save(t);
    }

    public List<Transaccion> listarTransacciones() {
        return transaccionRepo.findAll();
    }
}
