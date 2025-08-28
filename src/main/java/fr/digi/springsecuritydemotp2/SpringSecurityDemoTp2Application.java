package fr.digi.springsecuritydemotp2;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import java.util.HexFormat;

@SpringBootApplication
public class SpringSecurityDemoTp2Application {

    public static void main(String[] args) {

        //tp2a
        String[] prenoms = {"Test", "test2"};

        for (String prenom : prenoms) {
            try {
                System.out.println(prenom + " -> " + getHash(prenom));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.println();

        //tp2b
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String hash1 = encoder.encode("toto");
        System.out.println("hash1: "+ hash1);

        String hash2 = encoder.encode("toto");
        System.out.println("hash2: "+ hash2);

        System.out.println("Les hash sont identiques ? " + hash1.equals(hash2));

        String totohaseh = encoder.encode("toto");
        String newotohash = encoder.encode("toto");

        System.out.println(encoder.matches("toto", totohaseh));
        System.out.println(encoder.matches("toto", newotohash));

        //tp2d
        System.out.println("\n===== PARTIE 1 : ANALYSE JWT =====");

        String jwtToAnalyze = "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJKZSBuZSBzYWlzIHBhcyIsIm1lc3NhZ2UiOiLDoCBtb2kgbcOqbWUiLCJtZXNzYWdlLWNhY2jDqSI6InRyYXZhaWxsZSwgw6dhIGZpbml0IHRvdWpvdXJzIHBhciBwYXllciIsImxodW1vdXIiOiJqJ2VzdCBpbXBvcnRhbnQiLCJpYXQiOjE3NDQ4MzE5MTV9.wdaFguIzdkNKgVaYmSg5jHgYCDenufwjlJEL7T42fLA";

        String[] secretKeys = {
                "essayeDoncCetteChouetteCleSecreteOnVerraSiCaMarche",
                "maToutAutantChouetteCleSecreteQueJeChoisiCommeJeVeux"
        };

        System.out.println("JWT à analyser: " + jwtToAnalyze);
        System.out.println();

        for (String secretKey : secretKeys) {
            System.out.println("Test avec la clé: " + secretKey);
            analyzeJwt(jwtToAnalyze, secretKey);
        }

        System.out.println("===== CRÉATION JWT EXEMPLE =====");
        String secretKey = "maSuperCleSecrete123maSuperCleSecrete123";
        String message = "Voici une chaine à signer";

        String jwt = Jwts.builder()
                .subject("exemple")
                .claim("message", message)
                .issuedAt(new Date())
                .signWith(Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8)))
                .compact();

        System.out.println("JWT créé: " + jwt);

        try {
            SecretKey key = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
            Claims claims = Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(jwt)
                    .getPayload();

            System.out.println("Message extrait du JWT: " + claims.get("message"));
        } catch (Exception e) {
            System.out.println("Erreur décodage: " + e.getMessage());
        }

        SpringApplication.run(SpringSecurityDemoTp2Application.class, args);
    }

    //Tp2d
    public static void analyzeJwt(String jwt, String secretKey) {
        try {
            SecretKey key = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));

            Claims claims = Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(jwt)
                    .getPayload();

            System.out.println("  JWT VALIDE avec cette clé");
            System.out.println("  Subject: " + claims.getSubject());
            System.out.println("  Message: " + claims.get("message"));
            System.out.println("  Message-caché: " + claims.get("message-caché"));
            System.out.println("  Humour: " + claims.get("lhumour"));
            System.out.println("  Issued At: " + new Date(claims.getIssuedAt().getTime()));

        } catch (Exception e) {
            System.out.println("JWT INVALIDE avec cette clé: " + e.getMessage());
        }
        System.out.println();
    }

    //tp2a
    public static String getHash(String input) throws NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");

        byte[] hash = digest.digest(input.getBytes(StandardCharsets.UTF_8));
        String hex = HexFormat.of().formatHex(hash);
        return hex;
    }
}