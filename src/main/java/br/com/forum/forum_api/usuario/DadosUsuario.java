package br.com.forum.forum_api.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record DadosUsuario(
        @NotBlank
        String nome,

        @NotBlank
        @Email
        String email,

        @NotBlank
        @Pattern(regexp = "\\d{8}")
        String senha) {

        public DadosUsuario(String nome, String email) {
                this(nome, email, "*********");
        }
}
