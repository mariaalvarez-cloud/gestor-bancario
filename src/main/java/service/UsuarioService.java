package com.gestorbancario.service;

import com.gestorbancario.dto.UsuarioDTO;
import com.gestorbancario.entity.Usuario;
import com.gestorbancario.exception.ResourceNotFoundException;
import com.gestorbancario.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario crearUsuario(UsuarioDTO dto) {
        Usuario u = new Usuario();
        u.setNombre(dto.getNombre());
        u.setCorreo(dto.getCorreo());
        u.setPassword(dto.getPassword());
        return usuarioRepository.save(u);
    }

    public Usuario actualizarUsuario(Long id, UsuarioDTO dto) {
        Usuario u = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
        u.setNombre(dto.getNombre());
        u.setCorreo(dto.getCorreo());
        u.setPassword(dto.getPassword());
        return usuarioRepository.save(u);
    }

    public void eliminarUsuario(Long id) {
        Usuario u = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
        usuarioRepository.delete(u);
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }
}
