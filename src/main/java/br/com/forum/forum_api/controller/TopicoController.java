package br.com.forum.forum_api.controller;

import br.com.forum.forum_api.service.TopicoService;
import br.com.forum.forum_api.topico.dtos.DadosAtualizacaoTopico;
import br.com.forum.forum_api.topico.dtos.DadosCadastroTopico;
import br.com.forum.forum_api.topico.dtos.DadosListagemTopico;
import br.com.forum.forum_api.usuario.Usuario;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoService topicoService;

    @PostMapping
    @Transactional
    public ResponseEntity cadastrar(@RequestBody @Valid DadosCadastroTopico dadosJson, @AuthenticationPrincipal Usuario usuarioLogado) {
        var topicoCadastrado = topicoService.cadastrar(dadosJson, usuarioLogado);
        return ResponseEntity.ok(topicoCadastrado);
    }

    @GetMapping
    public ResponseEntity<Page<DadosListagemTopico>> listar(@PageableDefault(size = 10, sort = {"dataCriacao"}) Pageable paginacao) {
        return ResponseEntity.ok(topicoService.listar(paginacao));
    }

    @GetMapping("/{id}")
    public ResponseEntity detalhar(@PathVariable Long id) {
        var topicoDetalhado = topicoService.detalhar(id);
        return ResponseEntity.ok(topicoDetalhado);
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity alterar(@PathVariable Long id, @RequestBody @Valid DadosAtualizacaoTopico dadosJson, @AuthenticationPrincipal Usuario usuarioLogado) {
        var topicoAlterado = topicoService.alterar(id, dadosJson, usuarioLogado);
        return ResponseEntity.ok(topicoAlterado);
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity deletar(@PathVariable Long id, @AuthenticationPrincipal Usuario usuarioLogado) {
        topicoService.deletar(id, usuarioLogado);
        return ResponseEntity.noContent().build();
    }
}
