package br.com.forum.forum_api.validadores;

import br.com.forum.forum_api.exception.ValidacaoException;
import br.com.forum.forum_api.topico.TopicoRepository;
import br.com.forum.forum_api.topico.dtos.DadosCadastroTopico;
import br.com.forum.forum_api.usuario.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidarTopicosRepetidos implements InterfaceValidadores {

    @Autowired
    private TopicoRepository topicoRepository;

    @Override
    public void valida(DadosCadastroTopico dadosJson, Usuario autor) {
        var topicoExiste = topicoRepository.encontrarTopicosRepetidos(dadosJson.titulo(), dadosJson.mensagem(), autor.getId(), dadosJson.curso_id());
        if (topicoExiste != null) {
            throw new ValidacaoException("Tópico já cadastrado!");
        }
    }
}
