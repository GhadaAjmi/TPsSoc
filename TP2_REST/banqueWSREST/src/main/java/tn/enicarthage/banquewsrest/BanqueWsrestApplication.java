package tn.enicarthage.banquewsrest;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import tn.enicarthage.banquewsrest.entities.Compte;
import tn.enicarthage.banquewsrest.entities.TypeCompte;
import tn.enicarthage.banquewsrest.repositories.CompteRepository;

import java.util.Date;

@SpringBootApplication
public class BanqueWsrestApplication {

    public static void main(String[] args) {
        SpringApplication.run(BanqueWsrestApplication.class, args);
    }

    @Bean
    CommandLineRunner initComptes(CompteRepository compteRepository) {
        return args -> {
            compteRepository.save(new Compte(null, 4200.0, new Date(), TypeCompte.COURANT));
            compteRepository.save(new Compte(null, 15000.0, new Date(), TypeCompte.EPARGNE));
            compteRepository.save(new Compte(null, 890.40, new Date(), TypeCompte.COURANT));
            compteRepository.save(new Compte(null, 6300.0, new Date(), TypeCompte.EPARGNE));

            compteRepository.findAll().forEach(System.out::println);
        };
    }
}
