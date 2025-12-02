package br.unitins.topicos1.brincos.repository;

import java.util.List;

import br.unitins.topicos1.brincos.model.Brinco;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class BrincoRepository implements PanacheRepository<Brinco> {
    
    public List<Brinco> findByCor(String cor){
        return find("SELECT b FROM Brinco b WHERE b.cor LIKE ?1", "%"+cor+"%").list();
    }
}
