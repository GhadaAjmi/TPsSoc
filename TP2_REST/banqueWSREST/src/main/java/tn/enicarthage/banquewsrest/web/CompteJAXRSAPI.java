package tn.enicarthage.banquewsrest.web;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import tn.enicarthage.banquewsrest.entities.Compte;
import tn.enicarthage.banquewsrest.repositories.CompteRepository;

import java.util.List;

@Component
@Path("/banque")
public class CompteJAXRSAPI {

    @Autowired
    private CompteRepository compteRepository;

    @GET
    @Path("/comptes")
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public List<Compte> compteList() {
        return compteRepository.findAll();
    }

    @GET
    @Path("/comptes/{id}")
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Compte getCompte(@PathParam("id") Long id) {
        return compteRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Compte " + id + " introuvable"));
    }

    @POST
    @Path("/comptes")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Compte save(Compte compte) {
        compte.setId(null);
        return compteRepository.save(compte);
    }

    @PUT
    @Path("/comptes/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Compte update(@PathParam("id") Long id, Compte compte) {
        compte.setId(id);
        return compteRepository.save(compte);
    }

    @DELETE
    @Path("/comptes/{id}")
    public void delete(@PathParam("id") Long id) {
        compteRepository.deleteById(id);
    }
}
