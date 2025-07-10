package br.com.forum.forum_api.validadores;

import br.com.forum.forum_api.exception.ValidacaoException;
import br.com.forum.forum_api.topico.dtos.DadosCadastroTopico;
import br.com.forum.forum_api.topico.TopicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidarTopicosRepetidos implements InterfaceValidadores {

    @Autowired
    private TopicoRepository topicoRepository;

    public void valida(DadosCadastroTopico dadosJson) {
        if (dadosJson.titulo() == null || dadosJson.titulo().isBlank() || dadosJson.mensagem() == null || dadosJson.mensagem().isBlank() || dadosJson.autor_id() == null || dadosJson.curso_id() == null) {
            throw new ValidacaoException("Todos os campos devem ser preenchidos!");
        }

        var topicoExiste = topicoRepository.encontrarTopicosRepetidos(dadosJson.titulo(), dadosJson.mensagem(), dadosJson.autor_id(), dadosJson.curso_id());

        if(topicoExiste != null){
            throw new ValidacaoException("Tópico já cadastrado!");
        }
    }
}
