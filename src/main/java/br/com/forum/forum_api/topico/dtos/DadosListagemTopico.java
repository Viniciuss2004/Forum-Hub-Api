package br.com.forum.forum_api.topico.dtos;

import br.com.forum.forum_api.topico.Status;
import br.com.forum.forum_api.topico.Topico;

import java.time.LocalDateTime;

public record DadosListagemTopico(Long id, String titulo, LocalDateTime dataCriacao, Status status, String mensagem, String autor, String curso) {

    public DadosListagemTopico(Topico topico) {
        this(topico.getId(), topico.getTitulo(), topico.getDataCriacao(), topico.getStatus(), topico.getMensagem(), topico.getAutor().getNome(), topico.getCurso().getNome());
    }
}
