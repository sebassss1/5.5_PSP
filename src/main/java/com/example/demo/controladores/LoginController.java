package com.example.demo.controladores;

import com.example.demo.entidades.Usuario;
import com.example.demo.repositorios.UsuarioRepository;
import com.example.demo.seguridad.JWTAuthenticationConfig;
import com.example.demo.seguridad.PasswordEncryptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.apache.coyote.BadRequestException;

import java.util.List;

@RestController
public class LoginController {

    @Autowired
    JWTAuthenticationConfig jwtAuthtenticationConfig;
    
    @Autowired
    UsuarioRepository usuarioRepository;

    @PostMapping("/login")
    public String login(
            @RequestParam("user") String username,
            @RequestParam("encryptedPass") String encryptedPass)
            throws BadRequestException {

        List<Usuario> usuarios = usuarioRepository.getUsuarios();
        Usuario usuarioEncontrado = null;
        
        for (Usuario usuario : usuarios) {
            if (usuario.getUsername().equals(username) && 
                PasswordEncryptor.decrypt(usuario.getEncryptedPass()).equals(encryptedPass)) {
                usuarioEncontrado = usuario;
                break;
            }
        }
        
        if (usuarioEncontrado == null) {
            throw new BadRequestException("Usuario o contraseña incorrectos");
        }

        String token = jwtAuthtenticationConfig.getJWTToken(
                usuarioEncontrado.getUsername(),
                usuarioEncontrado.getRol().name()
        );

        return token;
    }
}
