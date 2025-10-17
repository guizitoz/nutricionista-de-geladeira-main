package com.senai.br.bancointegrado.controllers;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.senai.br.bancointegrado.models.Geladeira;
import com.senai.br.bancointegrado.services.GeladeiraService; 
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/geladeira")
public class GeladeiraController {

    @Autowired
    public  GeladeiraService geladeiraService;
    
    @GetMapping("/count")
    public Long count() {
        return geladeiraService.count();
    }
    
    @PostMapping("/salvar")
    public Geladeira salvar(@RequestBody Geladeira geladeira) {
        return geladeiraService.salvar(geladeira);
    }
    
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        boolean deletou = geladeiraService.delete(id);
        if (deletou) {
            return "Usuário removido com sucesso";
        }
        return "Falha ao remover o usuário";
    }

    @GetMapping("/find/{id}")
    public Geladeira find(@PathVariable Integer id) {
        return geladeiraService.findById(id);
    }

    @GetMapping("/list")
    public List<Geladeira> list() {
        return geladeiraService.listar();
    }

    @PutMapping("/atualizar/{id}")
    public Geladeira save(@PathVariable Integer id, @RequestBody Geladeira geladeira){
        return geladeiraService.save(geladeira, id);
    }

}
