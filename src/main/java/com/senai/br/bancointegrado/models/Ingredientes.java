package com.senai.br.bancointegrado.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import java.util.Set;

@Entity
@Table(name="ingredientes")
public class Ingredientes extends Receitas{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="id")
    private Integer id;

    @ManyToMany
    @JoinTable(
        name = "ingredientes_receita",
        joinColumns = @JoinColumn(name = "ingredientes_id", referencedColumnName = "id"),
        inverseJoinColumns = @JoinColumn(name = "receitas_id", referencedColumnName = "id")
    )
    private Set<Receitas> receitas;

    public Ingredientes() {
    }

    public Ingredientes(Integer id, Set<Receitas> receitas) {
        this.id = id;
        this.receitas = receitas;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Set<Receitas> getReceitas() {
        return receitas;
    }

    public void setReceitas(Set<Receitas> receitas) {
        this.receitas = receitas;
    }

    

}
