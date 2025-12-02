package br.unitins.topicos1.brincos.dto;

import br.unitins.topicos1.brincos.model.Brinco;

public record BrincoDTOResponse(
    Long id,
    String nome,
    Float tamanho,
    String nomeFormato,
    String cor,
    String nomeMaterial
) {
    public static BrincoDTOResponse valueOf(Brinco brinco){
        return new BrincoDTOResponse(
            brinco.getId(),
            brinco.getNome(),
            brinco.getTamanho(),
            brinco.getFormato().getNome(),  
            brinco.cor.iterator().next().getNome(),
            brinco.material.iterator().next().getNome()
        );
    }
}