package fr.digi.springsecuritydemotp2.service;

import fr.digi.springsecuritydemotp2.DTO.UserApp;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtAuthentificationService {

    private final String secret = "monSecretLeNieuGardeDeTouteMaVieEntierQuePersonneNeDoisSavoirEtQuiFaitAuMoins32Caracteres";

    public String generateToken(String username) {
        SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));

        return Jwts.builder()
                .subject(username)
                .claim("message", "voici une chaîne à signer")
                .issuedAt(new Date())
                .signWith(key)
                .compact();

    }

    public String generateToken(){
        return generateToken("exemple");
    }

    public boolean validateToken(String jwt){
        try {
            SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
            Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(jwt);
            return true;
        } catch (Exception e) {
            System.out.println("JWT invalide: " + e.getMessage());
            return false;
        }
    }

    public String getUsernameFromToken(String jwt){
        try {
            SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
            Claims claims = Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(jwt)
                    .getPayload();
            return claims.getSubject();
        } catch (Exception e) {
            return null;
        }
    }
}
