package com.gestorbancario.controller;

import com.gestorbancario.dto.UsuarioDTO;
import com.gestorbancario.entity.Usuario;
import com.gestorbancario.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping
    public Usuario crear(@RequestBody UsuarioDTO dto) { return service.crearUsuario(dto); }

    @GetMapping
    public List<Usuario> listar() { return service.listarUsuarios(); }

    @PutMapping("/{id}")
    public Usuario actualizar(@PathVariable Long id, @RequestBody UsuarioDTO dto) {
        return service.actualizarUsuario(id, dto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) { service.eliminarUsuario(id); }
}
