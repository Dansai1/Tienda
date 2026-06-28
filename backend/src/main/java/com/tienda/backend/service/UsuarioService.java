package com.tienda.backend.service;

import com.tienda.backend.entity.Usuario;
import com.tienda.backend.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listarTodos(){
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(Long id){
        return usuarioRepository.findById(id).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    public Usuario guardar(Usuario usuario){
        if (usuarioRepository.existsByEmail(usuario.getEmail())){
            throw  new RuntimeException("El correo ya esta registrado");
        }
        return usuarioRepository.save(usuario);
    }

    public Usuario actualizar(Long id, Usuario usuarioActualizado){
        Usuario usuario = buscarPorId(id);

        if(!usuario.getEmail().equals(usuarioActualizado.getEmail()) && usuarioRepository.existsByEmail(usuarioActualizado.getEmail())){
            throw new RuntimeException("El correo ya esta registrado");
        }

        usuario.setNombre(usuarioActualizado.getNombre());
        usuario.setEmail(usuarioActualizado.getEmail());
        usuario.setPassword(usuarioActualizado.getPassword());
        usuario.setRol(usuarioActualizado.getRol());

        return usuarioRepository.save(usuario);
    }

    public void eliminar(Long id){
        Usuario usuario = buscarPorId(id);
        usuario.setActivo(false);
        usuarioRepository.save(usuario);
    }

    public Usuario activar(Long id){
        Usuario usuario = buscarPorId(id);
        usuario.setActivo(true);
        return usuarioRepository.save(usuario);
    }

}
