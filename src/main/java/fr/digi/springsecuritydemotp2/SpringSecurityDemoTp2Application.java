package fr.digi.springsecuritydemotp2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

@SpringBootApplication
public class SpringSecurityDemoTp2Application {

    public static void main(String[] args) {

        String[] prenoms = {"Test", "test2"};

        for (String prenom : prenoms) {
            try {
                System.out.println(prenom + " -> " + getHash(prenom));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.println();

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

        SpringApplication.run(SpringSecurityDemoTp2Application.class, args);


    }

    public static String getHash(String input) throws NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");

        byte[] hash = digest.digest(input.getBytes(StandardCharsets.UTF_8));
        String hex = HexFormat.of().formatHex(hash);
        return hex;
    }

}
