package tn.enicarthage.banquewsrest;

import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tn.enicarthage.banquewsrest.web.CompteJAXRSAPI;

@Configuration
public class MyConfig {

    // Partie A : enregistrement des endpoints Jersey
    // (mettre @Bean en commentaire pour desactiver la servlet Jersey - Partie B)
    @Bean
    public ResourceConfig resourceConfig() {
        ResourceConfig jerseyServlet = new ResourceConfig();
        jerseyServlet.register(CompteJAXRSAPI.class);
        return jerseyServlet;
    }
}
