package fabriziopesaresi.ProgettoBE_U2_S2.payloads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record DipendenteDTO(
        @NotEmpty(message = "Username obbligatorio")
        String username,

        @NotEmpty(message = "Nome obbligatorio")
        String nome,

        @NotEmpty(message = "Cognome obbligatorio")
        String cognome,

        @Email(message = "Email non valida")
        @NotEmpty(message = "Email obbligatoria")
        String email,

        @NotEmpty(message = "Password obbligatoria")
        @Size(min = 4, message = "La password deve essere di almeno 4 caratteri") // Puoi aumentare a 8 se vuoi più sicurezza
        String password
) {}