package com.senai.br.bancointegrado.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.senai.br.bancointegrado.models.Usuario;
import com.senai.br.bancointegrado.services.UsuarioService; 
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    public  UsuarioService usuarioService;
    
    @GetMapping("/count")
    public Long count() {
        return usuarioService.count();
    }
    
    //Login
    @PostMapping("/cadastrar")
    public Usuario cadastro(@RequestBody Usuario usuario) {
        return usuarioService.cadastro(usuario);
    }
    
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        boolean deletou = usuarioService.delete(id);
        if (deletou) {
            return "Usuário removido com sucesso";
        }
        return "Falha ao remover o usuário";
    }

    @GetMapping("/find/{id}")
    public Usuario find(@PathVariable Integer id) {
        return usuarioService.findById(id);
    }

    @GetMapping("/list")
    public List<Usuario> list() {
        return usuarioService.listar();
    }

    //Alterar senha
    @PutMapping("/atualizar/{id}")
    public Usuario save(@PathVariable Integer id, @RequestBody Usuario usuario){
        return usuarioService.save(usuario, id);
    }

    @PostMapping("/login")
    public String usuario(@RequestParam String email, @RequestParam String senha) {
        return usuarioService.usuario(email, senha);
    }

    

}

