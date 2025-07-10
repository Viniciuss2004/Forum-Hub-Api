package br.com.forum.forum_api.topico.dtos;

import br.com.forum.forum_api.curso.DadosCurso;
import br.com.forum.forum_api.topico.Status;
import br.com.forum.forum_api.topico.Topico;
import br.com.forum.forum_api.usuario.DadosUsuario;

import java.time.LocalDateTime;

public record DadosDetalhamentoTopico(Long id, String titulo, LocalDateTime dataCriacao, Status status, String mensagem, DadosUsuario autor, DadosCurso curso) {

    public DadosDetalhamentoTopico(Topico topico) {
        this(topico.getId(), topico.getTitulo(), topico.getDataCriacao(), topico.getStatus(), topico.getMensagem(),
                new DadosUsuario(topico.getAutor().getNome(), topico.getAutor().getEmail()),
                new DadosCurso(topico.getCurso().getNome(), topico.getCurso().getCategoria()));
    }
}
