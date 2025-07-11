package br.com.forum.forum_api.usuario.login;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record DadosAutenticacao(
        @NotBlank
        @Email
        String email,

        @NotBlank
        @Pattern(regexp = ".{8}")
        String senha
) {
}
