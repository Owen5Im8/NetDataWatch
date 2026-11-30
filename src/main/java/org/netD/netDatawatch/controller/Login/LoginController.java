package org.netD.netDatawatch.controller.Login;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.netD.netDatawatch.dto.Login;
import org.netD.netDatawatch.model.Usuario;
import org.netD.netDatawatch.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag( name = "Login", description = "Acceso al sistema")
@RestController
@RequestMapping("/api/access")
@RequiredArgsConstructor
public class LoginController {
    private final UsuarioService usuaserv;

    @Operation(summary = "Valida credenciales", description = "valida credenciales del sistema")
    @PostMapping
    public ResponseEntity<Usuario> create(@RequestBody Login login)
    {
        Usuario user= usuaserv.findByLogin( login );
        if( user != null){
            return ResponseEntity.status(HttpStatus.CREATED).body(user);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build( );
    }
}
