package com.senai.br.bancointegrado.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.br.bancointegrado.models.Receitas;
import com.senai.br.bancointegrado.repositories.ReceitasRepository;

@Service
public class ReceitasService {
    @Autowired
    public ReceitasRepository receitasRepository;

    public Long count() {
        return receitasRepository.count();
    }

    public Receitas salvar(Receitas receitas) {
        return receitasRepository.save(receitas);
    }    

    public boolean delete(Integer id) {
        Receitas receitas = receitasRepository.findById(id).get();
        if(receitas != null) {
            receitasRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Receitas findById(Integer id) {
        return receitasRepository.findById(id).get();
    }    

    public List<Receitas> listar(){
            return receitasRepository.findAll();
    }

    public Receitas save(Receitas receitas, Integer id) {
        Receitas e = findById(id);
        if (e != null) {
            receitas.setId(id);
            return receitasRepository.save(receitas);
        }
        return null;
    }
}
