package br.com.forum.forum_api.topico;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TopicoRepository extends JpaRepository<Topico, Long> {

@Query("SELECT t FROM Topico t WHERE t.titulo = :titulo AND t.mensagem = :mensagem AND t.autor.id = :idAutor AND t.curso.id = :idCurso ORDER BY t.id DESC LIMIT 1")
    Topico encontrarTopicosRepetidos(String titulo, String mensagem, Long idAutor, Long idCurso);
}
