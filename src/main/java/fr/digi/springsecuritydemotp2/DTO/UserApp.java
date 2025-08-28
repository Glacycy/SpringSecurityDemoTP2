package fr.digi.springsecuritydemotp2.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserApp {
    private String username;
    private String password;
}
