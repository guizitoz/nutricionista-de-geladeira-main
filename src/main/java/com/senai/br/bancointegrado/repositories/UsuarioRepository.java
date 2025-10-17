package com.senai.br.bancointegrado.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.senai.br.bancointegrado.models.Usuario;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    @Query(value="select * from estudante where email =:email", nativeQuery = true)
    public Usuario findByEmail(String email);
}

