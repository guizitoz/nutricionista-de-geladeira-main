package com.senai.br.bancointegrado.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.senai.br.bancointegrado.models.Geladeira;

@Repository
public interface GeladeiraRepository extends JpaRepository<Geladeira, Integer> {
}


    
