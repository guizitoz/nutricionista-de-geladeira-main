package com.senai.br.bancointegrado.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="geladeira")
public class Geladeira{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="id")
    private Integer id;

    @Column(name="descricao_receitas")
    private String descricaoReceitas;

    @Column(name="tipos_receitas")
    private String tipoReceitas;

    public Geladeira() {
    }

    public Geladeira(Integer id, String descricaoReceitas, String tipoReceitas) {
        this.id = id;
        this.descricaoReceitas = descricaoReceitas;
        this.tipoReceitas = tipoReceitas;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescricaoReceitas() {
        return descricaoReceitas;
    }

    public void setDescricaoReceitas(String descricaoReceitas) {
        this.descricaoReceitas = descricaoReceitas;
    }

    public String getTipoReceitas() {
        return tipoReceitas;
    }

    public void setTipoReceitas(String tipoReceitas) {
        this.tipoReceitas = tipoReceitas;
    }

    
}
