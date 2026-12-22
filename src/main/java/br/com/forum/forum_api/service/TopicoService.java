package br.com.forum.forum_api.service;

import br.com.forum.forum_api.curso.CursoRepository;
import br.com.forum.forum_api.exception.ValidacaoException;
import br.com.forum.forum_api.topico.Status;
import br.com.forum.forum_api.topico.Topico;
import br.com.forum.forum_api.topico.TopicoRepository;
import br.com.forum.forum_api.topico.dtos.DadosAtualizacaoTopico;
import br.com.forum.forum_api.topico.dtos.DadosCadastroTopico;
import br.com.forum.forum_api.topico.dtos.DadosDetalhamentoTopico;
import br.com.forum.forum_api.topico.dtos.DadosListagemTopico;
import br.com.forum.forum_api.usuario.Usuario;
import br.com.forum.forum_api.validadores.InterfaceValidadores;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Service
public class TopicoService {

    // Ordenar por campos do autor (ex.: autor.senha) revelaria dados pela ordem dos resultados
    private static final Set<String> CAMPOS_ORDENACAO = Set.of("id", "titulo", "dataCriacao", "status");

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private List<InterfaceValidadores> validadores;

    public DadosDetalhamentoTopico cadastrar(DadosCadastroTopico dadosJson, Usuario autor) {
        var curso = cursoRepository.findById(dadosJson.curso_id())
                .orElseThrow(() -> new ValidacaoException("Curso não encontrado!"));

        validadores.forEach(v -> v.valida(dadosJson, autor));

        var topico = new Topico(null, dadosJson.titulo(), dadosJson.mensagem(), LocalDateTime.now(), Status.PENDENTE, autor, curso);
        topicoRepository.save(topico);
        return new DadosDetalhamentoTopico(topico);
    }

    public Page<DadosListagemTopico> listar(Pageable paginacao) {
        paginacao.getSort().forEach(ordem -> {
            if (!CAMPOS_ORDENACAO.contains(ordem.getProperty())) {
                throw new ValidacaoException("Ordenação inválida! Use: id, titulo, dataCriacao ou status.");
            }
        });
        return topicoRepository.findAll(paginacao).map(DadosListagemTopico::new);
    }

    public DadosDetalhamentoTopico detalhar(Long id) {
        return new DadosDetalhamentoTopico(buscarTopico(id));
    }

    public DadosDetalhamentoTopico alterar(Long id, DadosAtualizacaoTopico dadosJson, Usuario usuarioLogado) {
        var topico = buscarTopicoDoAutor(id, usuarioLogado);
        topico.atualizarInformacoes(dadosJson);
        topicoRepository.save(topico);
        return new DadosDetalhamentoTopico(topico);
    }

    public void deletar(Long id, Usuario usuarioLogado) {
        topicoRepository.delete(buscarTopicoDoAutor(id, usuarioLogado));
    }

    private Topico buscarTopico(Long id) {
        return topicoRepository.findById(id)
                .orElseThrow(() -> new ValidacaoException("Tópico não encontrado!"));
    }

    private Topico buscarTopicoDoAutor(Long id, Usuario usuarioLogado) {
        var topico = buscarTopico(id);
        if (!topico.getAutor().getId().equals(usuarioLogado.getId())) {
            throw new AccessDeniedException("Somente o autor pode alterar ou excluir o tópico!");
        }
        return topico;
    }
}
