package fr.digi.springsecuritydemotp2.controller;

import fr.digi.springsecuritydemotp2.DTO.UserApp;
import fr.digi.springsecuritydemotp2.entity.UserAppEntity;
import fr.digi.springsecuritydemotp2.service.JwtAuthentificationService;
import fr.digi.springsecuritydemotp2.service.UserAppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserAppService userService;

    @Autowired
    private JwtAuthentificationService jwtService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UserApp user) {
        try {
            if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Username requis");
            }

            if (user.getPassword() == null || user.getPassword().length() < 4) {
                return ResponseEntity.badRequest().body("Mot de passe requis (minimum 4 caractères)");
            }

            UserAppEntity createdUser = userService.createUser(user);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Utilisateur créé avec succès: " + createdUser.getUsername());

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body("Erreur: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserApp user) {
        if (user.getUsername() == null || user.getPassword() == null) {
            return ResponseEntity.badRequest().body("Username et password requis");
        }

        if (userService.authenticateUser(user.getUsername(), user.getPassword())) {
            String token = jwtService.generateToken(user.getUsername());

            System.out.println("Connexion réussie pour: " + user.getUsername());

            return ResponseEntity.ok(token);
        } else {
            System.out.println("Échec de connexion pour: " + user.getUsername());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Credentials invalides");
        }
    }

    @GetMapping("/verify-jwt/{jwt}")
    public ResponseEntity<Boolean> verifyJwt(@PathVariable String jwt) {
        boolean isValid = jwtService.validateToken(jwt);

        if (isValid) {
            String username = jwtService.getUsernameFromToken(jwt);
            System.out.println("JWT valide pour l'utilisateur: " + username);

            if (userService.findByUsername(username).isPresent()) {
                return ResponseEntity.ok(true);
            } else {
                System.out.println("Utilisateur n'existe plus en base: " + username);
                return ResponseEntity.ok(false);
            }
        }

        return ResponseEntity.ok(false);
    }

    @GetMapping("/status")
    public ResponseEntity<String> status() {
        return ResponseEntity.ok("Service d'authentification opérationnel");
    }
}