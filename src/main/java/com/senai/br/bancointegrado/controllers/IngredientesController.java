package com.senai.br.bancointegrado.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.senai.br.bancointegrado.models.Ingredientes;
import com.senai.br.bancointegrado.services.IngredientesService; 
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/ingredientes")
public class IngredientesController {

    @Autowired
    public  IngredientesService ingredientesService;
    
    @GetMapping("/count")
    public Long count() {
        return ingredientesService.count();
    }
    
    @PostMapping("/salvar")
    public Ingredientes salvar(@RequestBody Ingredientes ingredientes) {
        return ingredientesService.salvar(ingredientes);
    }
    
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        boolean deletou = ingredientesService.delete(id);
        if (deletou) {
            return "Usuário removido com sucesso";
        }
        return "Falha ao remover o usuário";
    }

    @GetMapping("/find/{id}")
    public Ingredientes find(@PathVariable Integer id) {
        return ingredientesService.findById(id);
    }

    @GetMapping("/list")
    public List<Ingredientes> list() {
        return ingredientesService.listar();
    }

    @PutMapping("/atualizar/{id}")
    public Ingredientes save(@PathVariable Integer id, @RequestBody Ingredientes ingredientes){
        return ingredientesService.save(ingredientes, id);
    }

}

