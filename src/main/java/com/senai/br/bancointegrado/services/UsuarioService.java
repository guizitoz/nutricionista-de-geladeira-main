package com.senai.br.bancointegrado.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.br.bancointegrado.models.Usuario;
import com.senai.br.bancointegrado.repositories.UsuarioRepository;

@Service
public class UsuarioService {
    @Autowired
    public UsuarioRepository usuarioRepository;

    public Long count() {
        return usuarioRepository.count();
    }

    public Usuario cadastro(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }    

    public boolean delete(Integer id) {
        Usuario usuario = usuarioRepository.findById(id).get();
        if(usuario != null) {
            usuarioRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Usuario findById(Integer id) {
        return usuarioRepository.findById(id).get();
    }    

    public List<Usuario> listar(){
            return usuarioRepository.findAll();
    }

    public Usuario save(Usuario usuario, Integer id) {
        Usuario e = findById(id);
        if (e != null) {
            usuario.setId(id);
            return usuarioRepository.save(usuario);
        }
        return null;
    }

    public String usuario(String email, String senha){
        Usuario usuario = usuarioRepository.findByEmail(email);
        if(usuario != null && senha.equals(usuario.getSenha())) {
            return "Login efetuado com sucesso!";
        }
        return "Falha ao realizar login";
    }
}

