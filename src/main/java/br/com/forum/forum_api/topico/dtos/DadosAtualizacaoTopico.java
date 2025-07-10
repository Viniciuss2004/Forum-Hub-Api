package br.com.forum.forum_api.topico.dtos;

import br.com.forum.forum_api.curso.DadosCurso;
import br.com.forum.forum_api.topico.Status;
import br.com.forum.forum_api.topico.Topico;
import br.com.forum.forum_api.usuario.DadosUsuario;

public record DadosAtualizacaoTopico(String titulo, Status status, String mensagem, DadosUsuario autor, DadosCurso curso) {

    public DadosAtualizacaoTopico(Topico topico) {
        this(topico.getTitulo(), topico.getStatus(), topico.getMensagem(),
                new DadosUsuario(topico.getAutor().getNome(), topico.getAutor().getEmail()),
                new DadosCurso(topico.getCurso().getNome(), topico.getCurso().getCategoria()));
    }
}
