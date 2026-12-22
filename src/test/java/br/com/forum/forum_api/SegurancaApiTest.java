package br.com.forum.forum_api;

import br.com.forum.forum_api.curso.Categoria;
import br.com.forum.forum_api.curso.Curso;
import br.com.forum.forum_api.curso.CursoRepository;
import br.com.forum.forum_api.security.TokenService;
import br.com.forum.forum_api.topico.Status;
import br.com.forum.forum_api.topico.Topico;
import br.com.forum.forum_api.topico.TopicoRepository;
import br.com.forum.forum_api.usuario.Usuario;
import br.com.forum.forum_api.usuario.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class SegurancaApiTest {

    private static final String SENHA = "senha-de-teste";

    @Autowired
    private MockMvc mvc;
    @Autowired
    private TokenService tokenService;
    @Autowired
    private PasswordEncoder encoder;
    @Autowired
    private UsuarioRepository usuarios;
    @Autowired
    private CursoRepository cursos;
    @Autowired
    private TopicoRepository topicos;

    private Usuario ana;
    private Usuario bia;
    private Curso curso;
    private Topico topicoDaAna;

    @BeforeEach
    void preparar() {
        topicos.deleteAll();
        usuarios.deleteAll();
        cursos.deleteAll();
        ana = usuarios.save(new Usuario(null, "Ana", "ana@forum.dev", encoder.encode(SENHA)));
        bia = usuarios.save(new Usuario(null, "Bia", "bia@forum.dev", encoder.encode(SENHA)));
        curso = cursos.save(new Curso(null, "Spring Boot", Categoria.TECNOLOGIA));
        topicoDaAna = topicos.save(new Topico(null, "Título", "Mensagem", LocalDateTime.now(), Status.PENDENTE, ana, curso));
    }

    @Test
    void deveExigirToken() throws Exception {
        mvc.perform(get("/topicos")).andExpect(status().isUnauthorized());
    }

    @Test
    void deveRecusarTokenInvalido() throws Exception {
        mvc.perform(get("/topicos").header("Authorization", "Bearer invalido")).andExpect(status().isUnauthorized());
    }

    @Test
    void deveRecusarTokenDeUsuarioRemovido() throws Exception {
        var token = tokenService.gerarToken(bia);
        usuarios.delete(bia);
        mvc.perform(get("/topicos").header("Authorization", "Bearer " + token)).andExpect(status().isUnauthorized());
    }

    @Test
    void deveFazerLogin() throws Exception {
        login("ana@forum.dev", SENHA, "10.0.0.1").andExpect(status().isOk()).andExpect(jsonPath("$.token").isNotEmpty());
    }

    @Test
    void deveResponderIgualParaSenhaErradaEEmailInexistente() throws Exception {
        var senhaErrada = login("ana@forum.dev", "errada", "10.0.0.2").andExpect(status().isUnauthorized()).andReturn();
        var emailInexistente = login("ninguem@forum.dev", "errada", "10.0.0.2").andExpect(status().isUnauthorized()).andReturn();
        assertEquals(senhaErrada.getResponse().getContentAsString(), emailInexistente.getResponse().getContentAsString());
    }

    @Test
    void deveBloquearLoginAposCincoFalhas() throws Exception {
        for (int i = 0; i < 5; i++) {
            login("ana@forum.dev", "errada", "10.0.0.3").andExpect(status().isUnauthorized());
        }
        login("ana@forum.dev", SENHA, "10.0.0.3").andExpect(status().isTooManyRequests());
        login("ana@forum.dev", SENHA, "10.0.0.4").andExpect(status().isOk());
    }

    @Test
    void autorDoTopicoDeveSerOUsuarioLogado() throws Exception {
        var json = """
                {"titulo": "Novo", "mensagem": "Texto", "curso_id": %d, "autor_id": %d}
                """.formatted(curso.getId(), ana.getId());
        mvc.perform(como(bia, post("/topicos")).content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.autor.nome").value("Bia"));
    }

    @Test
    void autorDeveAlterarOProprioTopico() throws Exception {
        mvc.perform(como(ana, put("/topicos/" + topicoDaAna.getId())).content(alteracao()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Alterado"));
        assertEquals("Alterado", topicos.findById(topicoDaAna.getId()).orElseThrow().getTitulo());
    }

    @Test
    void outroUsuarioNaoDeveAlterarOTopico() throws Exception {
        mvc.perform(como(bia, put("/topicos/" + topicoDaAna.getId())).content(alteracao())).andExpect(status().isForbidden());
        assertEquals("Título", topicos.findById(topicoDaAna.getId()).orElseThrow().getTitulo());
    }

    @Test
    void alterarTopicoNaoDeveMudarDadosDoAutorNemDoCurso() throws Exception {
        mvc.perform(como(ana, put("/topicos/" + topicoDaAna.getId())).content(alteracao())).andExpect(status().isOk());

        var autor = usuarios.findById(ana.getId()).orElseThrow();
        assertEquals("ana@forum.dev", autor.getEmail());
        assertTrue(encoder.matches(SENHA, autor.getSenha()));
        assertEquals("Spring Boot", cursos.findById(curso.getId()).orElseThrow().getNome());
    }

    @Test
    void outroUsuarioNaoDeveExcluirOTopico() throws Exception {
        mvc.perform(como(bia, delete("/topicos/" + topicoDaAna.getId()))).andExpect(status().isForbidden());
        assertTrue(topicos.existsById(topicoDaAna.getId()));
    }

    @Test
    void autorDeveExcluirOProprioTopico() throws Exception {
        mvc.perform(como(ana, delete("/topicos/" + topicoDaAna.getId()))).andExpect(status().isNoContent());
        assertFalse(topicos.existsById(topicoDaAna.getId()));
    }

    @Test
    void naoDeveExporEmailNemSenhaDoAutor() throws Exception {
        mvc.perform(como(bia, get("/topicos/" + topicoDaAna.getId())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.autor.nome").value("Ana"))
                .andExpect(jsonPath("$.autor.email").doesNotExist())
                .andExpect(jsonPath("$.autor.senha").doesNotExist());
    }

    @Test
    void naoDeveOrdenarPorDadosDoAutor() throws Exception {
        mvc.perform(como(bia, get("/topicos?sort=autor.senha"))).andExpect(status().isBadRequest());
        mvc.perform(como(bia, get("/topicos?sort=titulo"))).andExpect(status().isOk());
    }

    @Test
    void deveLimitarOTamanhoDaPagina() throws Exception {
        mvc.perform(como(bia, get("/topicos?size=5000"))).andExpect(jsonPath("$.size").value(100));
    }

    private MockHttpServletRequestBuilder como(Usuario usuario, MockHttpServletRequestBuilder requisicao) {
        return requisicao.header("Authorization", "Bearer " + tokenService.gerarToken(usuario)).contentType(MediaType.APPLICATION_JSON);
    }

    private ResultActions login(String email, String senha, String ip) throws Exception {
        var json = """
                {"email": "%s", "senha": "%s"}
                """.formatted(email, senha);
        return mvc.perform(post("/login").contentType(MediaType.APPLICATION_JSON).content(json).with(requisicao -> {
            requisicao.setRemoteAddr(ip);
            return requisicao;
        }));
    }

    // Tenta trocar também os dados do autor e do curso, como a versão antiga permitia
    private String alteracao() {
        return """
                {
                  "titulo": "Alterado", "mensagem": "Nova mensagem", "status": "CONCLUIDO",
                  "autor": {"nome": "Invasor", "email": "invasor@forum.dev", "senha": "%s"},
                  "curso": {"nome": "Outro curso", "categoria": "SAUDE"}
                }
                """.formatted(encoder.encode("invasor1"));
    }
}
