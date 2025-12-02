package br.unitins.topicos1.brincos.dto;

import br.unitins.topicos1.brincos.model.Colecao;

public record ColecaoDTOResponse(
    Long id,
    String nome
) {
    public static ColecaoDTOResponse valueOf(Colecao colecao){
        return new ColecaoDTOResponse(
            colecao.getId(),
            colecao.getNome());
    }
}
