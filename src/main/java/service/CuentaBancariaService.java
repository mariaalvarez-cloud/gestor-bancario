package com.gestorbancario.service;

import com.gestorbancario.dto.CuentaBancariaDTO;
import com.gestorbancario.entity.CuentaBancaria;
import com.gestorbancario.entity.Usuario;
import com.gestorbancario.exception.ResourceNotFoundException;
import com.gestorbancario.repository.CuentaBancariaRepository;
import com.gestorbancario.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CuentaBancariaService {

    private final CuentaBancariaRepository cuentaRepo;
    private final UsuarioRepository usuarioRepo;

    public CuentaBancariaService(CuentaBancariaRepository cuentaRepo, UsuarioRepository usuarioRepo) {
        this.cuentaRepo = cuentaRepo;
        this.usuarioRepo = usuarioRepo;
    }

    public CuentaBancaria crearCuenta(CuentaBancariaDTO dto) {
        Usuario u = usuarioRepo.findById(dto.getUsuarioId())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        CuentaBancaria c = new CuentaBancaria();
        c.setNumeroCuenta(dto.getNumeroCuenta());
        c.setSaldo(dto.getSaldo() != null ? dto.getSaldo() : 0.0);
        c.setUsuario(u);

        return cuentaRepo.save(c);
    }

    public List<CuentaBancaria> listarCuentas() {
        return cuentaRepo.findAll();
    }

    public Double consultarSaldo(Long cuentaId) {
        CuentaBancaria c = cuentaRepo.findById(cuentaId)
                .orElseThrow(() -> new ResourceNotFoundException("Cuenta no encontrada"));
        return c.getSaldo();
    }
}
