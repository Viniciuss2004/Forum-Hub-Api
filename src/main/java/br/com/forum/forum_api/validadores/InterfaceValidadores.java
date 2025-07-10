package br.com.forum.forum_api.validadores;

import br.com.forum.forum_api.topico.dtos.DadosAtualizacaoTopico;
import br.com.forum.forum_api.topico.dtos.DadosCadastroTopico;

public interface InterfaceValidadores {

   default void valida(DadosCadastroTopico dadosJson) {}
   default void valida(DadosAtualizacaoTopico dadosJson) {}
}
