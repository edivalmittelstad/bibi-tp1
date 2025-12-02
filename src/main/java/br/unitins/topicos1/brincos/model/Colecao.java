package br.unitins.topicos1.brincos.model;

import jakarta.persistence.Entity;

@Entity
public class Colecao extends DefaultEntity{
    
    private String nome;


    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }
}

