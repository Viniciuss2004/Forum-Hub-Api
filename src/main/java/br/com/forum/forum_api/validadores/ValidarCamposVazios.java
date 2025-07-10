package br.com.forum.forum_api.validadores;

import br.com.forum.forum_api.exception.ValidacaoException;
import br.com.forum.forum_api.topico.dtos.DadosAtualizacaoTopico;
import br.com.forum.forum_api.topico.dtos.DadosCadastroTopico;
import org.springframework.stereotype.Component;

@Component
public class ValidarCamposVazios implements InterfaceValidadores {

    public void valida(DadosCadastroTopico dadosJson) {
        if (dadosJson.titulo() == null || dadosJson.titulo().isBlank()) {
            throw new ValidacaoException("Título deve ser preenchido.");
        }

        if (dadosJson.mensagem() == null || dadosJson.mensagem().isBlank()) {
            throw new ValidacaoException("Mensagem deve ser preenchida.");
        }

        if (dadosJson.autor_id() == null) {
            throw new ValidacaoException("ID do autor deve ser informado.");
        }

        if (dadosJson.curso_id() == null) {
            throw new ValidacaoException("ID do curso deve ser informado.");
        }
    }


    public void valida(DadosAtualizacaoTopico dadosJson) {
        if (dadosJson.titulo() == null || dadosJson.titulo().isBlank()) {
            throw new ValidacaoException("Título deve ser preenchido.");
        }

        if (dadosJson.mensagem() == null || dadosJson.mensagem().isBlank()) {
            throw new ValidacaoException("Mensagem deve ser preenchida.");
        }

        if (dadosJson.status() == null) {
            throw new ValidacaoException("Status deve ser especificado.");
        }

        if (dadosJson.autor() == null) {
            throw new ValidacaoException("Autor deve ser informado.");
        }

        if (dadosJson.autor().nome() == null || dadosJson.autor().nome().isBlank()) {
            throw new ValidacaoException("Nome do autor deve ser informado.");
        }

        if (dadosJson.autor().email() == null || dadosJson.autor().email().isBlank()) {
            throw new ValidacaoException("Email do autor deve ser informado.");
        }

        if (dadosJson.curso() == null) {
            throw new ValidacaoException("Curso deve ser informado.");
        }

        if (dadosJson.curso().nome() == null || dadosJson.curso().nome().isBlank()) {
            throw new ValidacaoException("Nome do curso deve ser informado.");
        }

        if (dadosJson.curso().categoria() == null) {
            throw new ValidacaoException("Categoria do curso deve ser informada.");
        }
    }
}
