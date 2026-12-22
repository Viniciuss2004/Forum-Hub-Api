package br.com.forum.forum_api.controller;

import br.com.forum.forum_api.security.DadosTokenJWT;
import br.com.forum.forum_api.security.LimiteTentativasLogin;
import br.com.forum.forum_api.security.TokenService;
import br.com.forum.forum_api.usuario.Usuario;
import br.com.forum.forum_api.usuario.login.DadosAutenticacao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AutenticacaoController {

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private LimiteTentativasLogin limiteTentativas;

    @PostMapping
    public ResponseEntity login(@RequestBody @Valid DadosAutenticacao dadosLogin, HttpServletRequest request) {
        var ip = request.getRemoteAddr();
        if (limiteTentativas.bloqueado(ip)) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body("Muitas tentativas de login. Tente novamente mais tarde.");
        }

        try {
            var authenticationToken = new UsernamePasswordAuthenticationToken(dadosLogin.email(), dadosLogin.senha());
            var authentication = manager.authenticate(authenticationToken);
            var tokenJWT = tokenService.gerarToken((Usuario) authentication.getPrincipal());
            return ResponseEntity.ok(new DadosTokenJWT(tokenJWT));
        } catch (AuthenticationException exception) {
            limiteTentativas.registrarFalha(ip);
            throw exception;
        }
    }
}
