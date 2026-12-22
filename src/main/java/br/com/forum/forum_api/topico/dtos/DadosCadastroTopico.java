package br.com.forum.forum_api.topico.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record DadosCadastroTopico(
        @NotBlank(message = "Titulo está vazio!")
        @Size(max = 255, message = "Titulo deve ter até 255 caracteres!")
        String titulo,

        @NotBlank(message = "Mensagem está vazio!")
        String mensagem,

        @NotNull(message = "Curso está vazio!")
        Long curso_id) {
}
