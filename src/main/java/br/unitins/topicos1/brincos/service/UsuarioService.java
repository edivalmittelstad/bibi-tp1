package br.unitins.topicos1.brincos.service;

import java.util.List;

import br.unitins.topicos1.brincos.dto.UsuarioDTO;
import br.unitins.topicos1.brincos.dto.UsuarioDTOResponse;
import br.unitins.topicos1.brincos.model.Usuario;
import java.util.Optional;

public interface UsuarioService {
    List<UsuarioDTOResponse> findAll();
    Optional<Usuario> findByLogin(String login);
    Usuario findByLoginAndSenha(String login, String senha);
    Usuario findById(Long id);
    UsuarioDTOResponse create(UsuarioDTO dto);
}