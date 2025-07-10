package br.com.forum.forum_api.topico;

import br.com.forum.forum_api.curso.Curso;
import br.com.forum.forum_api.topico.dtos.DadosAtualizacaoTopico;
import br.com.forum.forum_api.usuario.Usuario;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.*;

import java.time.LocalDateTime;

@Table(name = "topico")
@Entity(name = "Topico")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Topico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String mensagem;
    private LocalDateTime dataCriacao;

    @Enumerated(EnumType.STRING)
    private Status status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "autor_id")
    private Usuario autor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "curso_id")
    private Curso curso;

    public void atualizarInformacoes(@Valid DadosAtualizacaoTopico dadosJson) {

        if (dadosJson.titulo() != null && !dadosJson.titulo().isBlank()) {
            this.titulo = dadosJson.titulo();
        }

        if (dadosJson.mensagem() != null && !dadosJson.mensagem().isBlank()) {
            this.mensagem = dadosJson.mensagem();
        }

        if (dadosJson.status() != null) {
            this.status = dadosJson.status();
        }

        if (dadosJson.autor() != null) {
            if (this.autor != null) {
                if (dadosJson.autor().nome() != null && !dadosJson.autor().nome().isBlank()) {
                    this.autor.setNome(dadosJson.autor().nome());
                }
                if (dadosJson.autor().email() != null && !dadosJson.autor().email().isBlank()) {
                    this.autor.setEmail(dadosJson.autor().email());
                }
                if (dadosJson.autor().senha() != null && !dadosJson.autor().senha().isBlank()) {
                    this.autor.setSenha(dadosJson.autor().senha());
                }
            }
        }

        if (dadosJson.curso() != null) {
            if (this.curso != null) {
                if (dadosJson.curso().nome() != null && !dadosJson.curso().nome().isBlank()) {
                    this.curso.setNome(dadosJson.curso().nome());
                }
                if (dadosJson.curso().categoria() != null) {
                    this.curso.setCategoria(dadosJson.curso().categoria());
                }
            }
        }
    }
}
