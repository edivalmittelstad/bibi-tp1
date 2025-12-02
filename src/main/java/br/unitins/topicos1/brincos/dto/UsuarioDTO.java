package br.unitins.topicos1.brincos.dto;

public record UsuarioDTO (
    String login,
    String senha,
    int idPerfil
) {

}