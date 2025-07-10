package br.com.forum.forum_api.service;

import br.com.forum.forum_api.curso.CursoRepository;
import br.com.forum.forum_api.exception.ValidacaoException;
import br.com.forum.forum_api.topico.*;
import br.com.forum.forum_api.topico.dtos.DadosAtualizacaoTopico;
import br.com.forum.forum_api.topico.dtos.DadosCadastroTopico;
import br.com.forum.forum_api.topico.dtos.DadosDetalhamentoTopico;
import br.com.forum.forum_api.usuario.UsuarioRepository;
import br.com.forum.forum_api.validadores.InterfaceValidadores;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TopicoService {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private List<InterfaceValidadores> validadores;

    public DadosCadastroTopico cadastrar(DadosCadastroTopico dadosJson) {
        var autor = usuarioRepository.findById(dadosJson.autor_id());

        if(autor.isEmpty()){
            throw new ValidacaoException("Usuário não encontrado!");
        }

        var curso = cursoRepository.findById(dadosJson.curso_id());

        if(curso.isEmpty()){
            throw new ValidacaoException("Curso não encontrado!");
        }

        validadores.forEach(v -> v.valida(dadosJson));

        var data = LocalDateTime.now();
        var status = Status.PENDENTE;

        var topico = new Topico(null, dadosJson.titulo(), dadosJson.mensagem(), data, status, autor.get(), curso.get());
        topicoRepository.save(topico);

        return new DadosCadastroTopico(topico.getTitulo(), topico.getMensagem(), topico.getAutor().getId(), topico.getCurso().getId());
    }

    public DadosDetalhamentoTopico detalhar(Long id) {
        if (id == null) {
            throw new ValidacaoException("Id precisa ser especificado!");
        }

        if (topicoRepository.findById(id).isEmpty()) {
            throw new ValidacaoException("Tópico não encontrado!");
        }

        var topicoBuscado = topicoRepository.getReferenceById(id);

        return new DadosDetalhamentoTopico(topicoBuscado);
    }

    public DadosAtualizacaoTopico alterar(Long id, DadosAtualizacaoTopico dadosJson) {
        if (id == null) {
            throw new ValidacaoException("Id precisa ser especificado!");
        }

        var topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ValidacaoException("Tópico não encontrado!"));

        validadores.forEach(v -> v.valida(dadosJson));

        topico.atualizarInformacoes(dadosJson);

        topicoRepository.save(topico);

        return new DadosAtualizacaoTopico(topico);
    }

    public void deletar(Long id) {
        if (id == null) {
            throw new ValidacaoException("Id precisa ser especificado!");
        }

        if (topicoRepository.findById(id).isEmpty()) {
            throw new ValidacaoException("Tópico não encontrado!");
        }

        topicoRepository.deleteById(id);
    }
}
