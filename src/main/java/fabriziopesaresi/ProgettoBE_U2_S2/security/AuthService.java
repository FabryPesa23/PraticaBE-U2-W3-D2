package fabriziopesaresi.ProgettoBE_U2_S2.security;

import fabriziopesaresi.ProgettoBE_U2_S2.entities.Dipendente;
import fabriziopesaresi.ProgettoBE_U2_S2.exceptions.UnauthorizedException;
import fabriziopesaresi.ProgettoBE_U2_S2.payloads.LoginDTO;
import fabriziopesaresi.ProgettoBE_U2_S2.services.DipendentiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private DipendentiService dipendentiService;

    @Autowired
    private JWTTools jwtTools;

    @Autowired
    private PasswordEncoder bcrypt;

    public String authenticateUserAndGenerateToken(LoginDTO body) {
        Dipendente user = dipendentiService.findByEmail(body.email());

        if (bcrypt.matches(body.password(), user.getPassword())) {
            return jwtTools.createToken(user);
        } else {

            throw new UnauthorizedException("Credenziali non valide! Effettua di nuovo il login.");
        }
    }
}