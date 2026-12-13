package tn.enicarthage.banquewsrest.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import tn.enicarthage.banquewsrest.entities.Compte;
import tn.enicarthage.banquewsrest.repositories.CompteRepository;

import java.util.List;

@RestController
@RequestMapping("/banque")
public class CompteRESTController {

    private final CompteRepository compteRepository;

    public CompteRESTController(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    @GetMapping(value = "/comptes",
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public List<Compte> compteList() {
        return compteRepository.findAll();
    }

    @GetMapping(value = "/comptes/{id}",
            produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public Compte getCompte(@PathVariable Long id) {
        return compteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Compte " + id + " introuvable"));
    }

    @PostMapping("/comptes")
    public Compte save(@RequestBody Compte compte) {
        compte.setId(null);
        return compteRepository.save(compte);
    }

    @PutMapping("/comptes/{id}")
    public Compte update(@PathVariable Long id, @RequestBody Compte compte) {
        compte.setId(id);
        return compteRepository.save(compte);
    }

    @DeleteMapping("/comptes/{id}")
    public void delete(@PathVariable Long id) {
        compteRepository.deleteById(id);
    }
}
