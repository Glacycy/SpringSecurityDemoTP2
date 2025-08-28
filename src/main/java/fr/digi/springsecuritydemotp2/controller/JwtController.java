package fr.digi.springsecuritydemotp2.controller;

import fr.digi.springsecuritydemotp2.DTO.UserApp;
import fr.digi.springsecuritydemotp2.service.JwtAuthentificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
public class JwtController {

    @Autowired
    private JwtAuthentificationService jwtService;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserApp user) {
        if (user.getUsername() != null && user.getPassword() != null) {
            String token = jwtService.generateToken(user.getUsername());
            return ResponseEntity.ok(token);
        }

        return ResponseEntity.badRequest().body("Username et password requis");
    }


    @GetMapping("/create-jwt")
    public String createJwt() {
        return jwtService.generateToken();
    }

    @GetMapping("/get-jwt")
    public ResponseEntity<String> getJwt() {
        String jwt = jwtService.generateToken();

        System.out.println("JWT généré: " + jwt);
        System.out.println("Username extrait: " + jwtService.getUsernameFromToken(jwt));

        return ResponseEntity.ok(jwt);
    }

    @GetMapping("/verify-jwt/{jwt}")
    public ResponseEntity<Boolean> verifyJwt(@PathVariable String jwt) {
        boolean isValid = jwtService.validateToken(jwt);

        if (isValid) {
            String username = jwtService.getUsernameFromToken(jwt);
            System.out.println("JWT valide pour l'utilisateur: " + username);
        }

        return ResponseEntity.ok(isValid);
    }
}