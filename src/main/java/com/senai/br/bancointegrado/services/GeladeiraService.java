package com.senai.br.bancointegrado.services;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.br.bancointegrado.models.Geladeira;
import com.senai.br.bancointegrado.repositories.GeladeiraRepository;

@Service
public class GeladeiraService {
    @Autowired
    public GeladeiraRepository geladeiraRepository;

    public Long count() {
        return geladeiraRepository.count();
    }

    public Geladeira salvar(Geladeira geladeira) {
        return geladeiraRepository.save(geladeira);
    }    

    public boolean delete(Integer id) {
        Geladeira geladeira = geladeiraRepository.findById(id).get();
        if(geladeira != null) {
            geladeiraRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Geladeira findById(Integer id) {
        return geladeiraRepository.findById(id).get();
    }    

    public List<Geladeira> listar(){
            return geladeiraRepository.findAll();
    }

    public Geladeira save(Geladeira geladeira, Integer id) {
        Geladeira e = findById(id);
        if (e != null) {
            geladeira.setId(id);
            return geladeiraRepository.save(geladeira);
        }
        return null;
    }
}

