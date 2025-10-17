package com.senai.br.bancointegrado.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.br.bancointegrado.models.Ingredientes;
import com.senai.br.bancointegrado.repositories.IngredientesRepository;

@Service
public class IngredientesService {
    @Autowired
    public IngredientesRepository ingredientesRepository;

    public Long count() {
        return ingredientesRepository.count();
    }

    public Ingredientes salvar(Ingredientes ingredientes) {
        return ingredientesRepository.save(ingredientes);
    }    

    public boolean delete(Integer id) {
        Ingredientes ingredientes = ingredientesRepository.findById(id).get();
        if(ingredientes != null) {
            ingredientesRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Ingredientes findById(Integer id) {
        return ingredientesRepository.findById(id).get();
    }    

    public List<Ingredientes> listar(){
            return ingredientesRepository.findAll();
    }

    public Ingredientes save(Ingredientes ingredientes, Integer id) {
        Ingredientes e = findById(id);
        if (e != null) {
            ingredientes.setId(id);
            return ingredientesRepository.save(ingredientes);
        }
        return null;
    }
}
