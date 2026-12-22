package br.com.forum.forum_api.validadores;

import br.com.forum.forum_api.topico.dtos.DadosCadastroTopico;
import br.com.forum.forum_api.usuario.Usuario;

public interface InterfaceValidadores {
    void valida(DadosCadastroTopico dadosJson, Usuario autor);
}
