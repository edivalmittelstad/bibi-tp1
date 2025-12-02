package br.unitins.topicos1.brincos.service;

import java.util.List;

import br.unitins.topicos1.brincos.dto.BrincoDTO;
import br.unitins.topicos1.brincos.dto.BrincoDTOResponse;
import br.unitins.topicos1.brincos.model.Brinco;
import br.unitins.topicos1.brincos.model.Cor;
import br.unitins.topicos1.brincos.model.Formato;
import br.unitins.topicos1.brincos.model.Material;
import br.unitins.topicos1.brincos.repository.BrincoRepository;
import br.unitins.topicos1.brincos.repository.CorRepository;
import br.unitins.topicos1.brincos.repository.FormatoRepository;
import br.unitins.topicos1.brincos.repository.MaterialRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class BrincoServiceImpl implements BrincoService{

    @Inject
    BrincoRepository repository;

    @Inject
    MaterialRepository repositoryMaterial;

    @Inject
    FormatoRepository repositoryFormato;

    @Inject
    CorRepository repositoryCor;

    @Override
    public List<BrincoDTOResponse> findAll() {
           return repository
                    .listAll()
                    .stream()
                    .map(B -> BrincoDTOResponse.valueOf(B))
                    .toList();
    }

    @Override
    public List<BrincoDTOResponse> findByCor(String cor) {
        return repository
                    .findByCor(cor)
                    .stream()
                    .map(B -> BrincoDTOResponse.valueOf(B))
                    .toList();
    }

    @Override
    public BrincoDTOResponse findById(Long id) {
        Brinco brinco = repository.findById(id);
        if (brinco == null) {
            return null;    
        }
        return BrincoDTOResponse.valueOf(brinco);
    }

    @Override
    @Transactional
    public BrincoDTOResponse create(BrincoDTO dto){

        Brinco brinco = new Brinco();
        brinco.setNome(dto.nome());
        brinco.setTamanho(dto.tamanho());

        Cor cor = repositoryCor.findById(dto.idCor());
        brinco.cor.add(cor);

        Formato formato = repositoryFormato.findById(dto.idFormato());
        brinco.setFormato(formato);

        Material material = repositoryMaterial.findById(dto.idMaterial());
        brinco.material.add(material);

        repository.persist(brinco);

        return BrincoDTOResponse.valueOf(brinco);
    }

    @Override
    @Transactional
    public void update(Long id, BrincoDTO dto){

        Brinco edicaoBrinco = repository.findById(id);
        edicaoBrinco.setNome(dto.nome());
        edicaoBrinco.setTamanho(dto.tamanho());

        Cor cor = repositoryCor.findById(dto.idCor());
        edicaoBrinco.cor.add(cor);

        Formato formato = repositoryFormato.findById(dto.idFormato());
        edicaoBrinco.setFormato(formato);

        Material material = repositoryMaterial.findById(dto.idMaterial());
        edicaoBrinco.material.add(material);
    }

    @Override
    @Transactional
    public void delete(Long id){
        repository.deleteById(id);
    }

}

