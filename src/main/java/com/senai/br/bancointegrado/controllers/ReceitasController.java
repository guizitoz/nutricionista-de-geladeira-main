package com.senai.br.bancointegrado.controllers;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.senai.br.bancointegrado.models.Receitas;
import com.senai.br.bancointegrado.services.ReceitasService; 
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/receitas")
public class ReceitasController {

    @Autowired
    public  ReceitasService receitasService;
    
    @GetMapping("/count")
    public Long count() {
        return receitasService.count();
    }
    
    @PostMapping("/salvar")
    public Receitas salvar(@RequestBody Receitas receitas) {
        return receitasService.salvar(receitas);
    }
    
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        boolean deletou = receitasService.delete(id);
        if (deletou) {
            return "Usuário removido com sucesso";
        }
        return "Falha ao remover o usuário";
    }

    @GetMapping("/find/{id}")
    public Receitas find(@PathVariable Integer id) {
        return receitasService.findById(id);
    }

    @GetMapping("/list")
    public List<Receitas> list() {
        return receitasService.listar();
    }

    @PutMapping("/atualizar/{id}")
    public Receitas save(@PathVariable Integer id, @RequestBody Receitas receitas){
        return receitasService.save(receitas, id);
    }

}
