package com.example.FranLucuixProyectoIntegrado.controllers;

import com.example.FranLucuixProyectoIntegrado.DTOs.UsuarioDTO;
import com.example.FranLucuixProyectoIntegrado.entities.Carrito;
import com.example.FranLucuixProyectoIntegrado.entities.Usuario;
import com.example.FranLucuixProyectoIntegrado.repositories.IUsuarioRepository;
import com.example.FranLucuixProyectoIntegrado.services.DTOConverter;
import com.example.FranLucuixProyectoIntegrado.services.EmailService;
import com.example.FranLucuixProyectoIntegrado.services.JwtService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private DTOConverter conversorDTO;

    @Autowired
    private IUsuarioRepository usuarioRepository;

    @Autowired
    private EmailService emailService;
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.username(), loginRequest.password()
                    )
            );

            Usuario usuario = usuarioRepository.findByNombreOrEmail(
                    loginRequest.username(), loginRequest.username()
            ).orElseThrow();

            String token = jwtService.generateToken(usuario);

            return ResponseEntity.ok(new LoginResponse(
                    usuario.getIdUsuario(),
                    usuario.getNombre(),
                    usuario.getEmail(),
                    usuario.getRol(),
                    token
            ));

        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciales inválidas");
        }
    }


    @PostMapping("/registro")
    public ResponseEntity<?> registrarUsuario(@Valid @RequestBody UsuarioDTO usuarioDTO) {
        if (usuarioRepository.findByNombre(usuarioDTO.getNombre()).isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Nombre de usuario ya está en uso");
        }

        if (usuarioRepository.findByEmail(usuarioDTO.getEmail()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email ya está registrado");
        }

        Usuario usuario = conversorDTO.usuarioToEntity(usuarioDTO);
        usuario.setPassword(passwordEncoder.encode(usuarioDTO.getPassword()));
        usuario.setRol("CLIENTE");

        Carrito carrito = new Carrito();
        usuario.setCarrito(carrito);
        carrito.setUsuario(usuario);

        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        String htmlBienvenida =
                "<h2>¡Hola, " + usuarioDTO.getNombre() + "!</h2>"
                        + "<p>Gracias por registrarte en <strong>La Tienda de Música</strong>.</p>"
                        + "<p>Explora nuestro catálogo de instrumentos, vinilos y merchandising exclusivo.</p>"
                        + "<p><a href=\"https://midominio.com\" "
                        + "style=\"background-color:#007bff;color:#fff;padding:10px 12px;text-decoration:none;border-radius:6px;display:inline-block;\">"
                        + "🎸 Ir a la tienda</a></p>"
                        + "<p>¡Nos alegra tenerte con nosotros!<br><strong>El equipo de La Tienda de Música</strong></p>";

        emailService.enviarCorreo(
                usuarioDTO.getEmail(),
                "¡Bienvenido a la Tienda de Música!",
                htmlBienvenida
        );


        String token = jwtService.generateToken(usuarioGuardado);
        return ResponseEntity.ok(new RegistroResponse(
                conversorDTO.usuarioToDTO(usuarioGuardado),
                token
        ));
    }


    public record LoginRequest(String username, String password) {}
    public record LoginResponse(int idUsuario, String nombre, String email, String rol, String token) {}
    public record RegistroResponse(Object usuarioDTO, String token) {}
}
