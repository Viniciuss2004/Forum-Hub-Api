package br.com.forum.forum_api.topico;

import br.com.forum.forum_api.curso.Curso;
import br.com.forum.forum_api.topico.dtos.DadosAtualizacaoTopico;
import br.com.forum.forum_api.usuario.Usuario;
import jakarta.persistence.*;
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

    public void atualizarInformacoes(DadosAtualizacaoTopico dadosJson) {
        this.titulo = dadosJson.titulo();
        this.mensagem = dadosJson.mensagem();
        this.status = dadosJson.status();
    }
}
