package com.senai.br.bancointegrado.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.senai.br.bancointegrado.models.Receitas;

@Repository
public interface ReceitasRepository extends JpaRepository<Receitas, Integer> {
}

