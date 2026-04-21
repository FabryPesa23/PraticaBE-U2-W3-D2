package fabriziopesaresi.ProgettoBE_U2_S2.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        // Disabilitiamo i comportamenti di default che non ci servono per le API REST
        httpSecurity.formLogin(http -> http.disable());
        httpSecurity.csrf(http -> http.disable());

        // Gestione delle sessioni: essendo JWT, vogliamo che siano STATELESS (senza stato sul server)
        httpSecurity.sessionManagement(http -> http.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        // Regole di autorizzazione
        httpSecurity.authorizeHttpRequests(http -> {
            // Permettiamo a TUTTI di fare il login e la registrazione
            // (Assicurati che i tuoi endpoint inizino con /auth o modificali qui sotto)
            http.requestMatchers("/auth/**").permitAll();

            // Per tutto il resto serve essere autenticati
            http.anyRequest().authenticated();
        });

        return httpSecurity.build();
    }
    @Bean
    public BCryptPasswordEncoder getBCrypt() {
        return new BCryptPasswordEncoder();
    }
}
