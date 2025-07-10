package br.com.forum.forum_api.topico.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DadosCadastroTopico(
        @NotBlank(message = "Titulo está vazio!")
        String titulo,

        @NotBlank(message = "Mensagem está vazio!")
        String mensagem,

        @NotNull(message = "Autor está vazio!")
        Long autor_id,

        @NotNull(message = "Curso está vazio!")
        Long curso_id) {
}
