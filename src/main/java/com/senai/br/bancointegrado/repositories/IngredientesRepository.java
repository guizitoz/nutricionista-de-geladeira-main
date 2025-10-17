package com.senai.br.bancointegrado.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.senai.br.bancointegrado.models.Ingredientes;

@Repository
public interface IngredientesRepository extends JpaRepository<Ingredientes, Integer> {
}
