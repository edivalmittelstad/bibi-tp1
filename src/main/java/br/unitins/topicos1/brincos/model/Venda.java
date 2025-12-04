package br.unitins.topicos1.brincos.model;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

@Entity
abstract public class Venda extends DefaultEntity{
    
    private Boolean status;
    private Float valor_total;


    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "vendas_produtos",
        joinColumns = @JoinColumn(name = "id"),
        inverseJoinColumns = @JoinColumn(name = "id_produto") 
    )
    public Set<Produto> produtos = new HashSet<>();

    public Boolean getStatus() {
        return status;
    }
    public void setStatus(Boolean status) {
        this.status = status;
    }

    public Float getValorTotal() {
        return valor_total;
    }
    public void setValorTotal(Float valor_total) {
        this.valor_total = valor_total;
    }


} 

