package tn.enicarthage.banque.service;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import tn.enicarthage.banque.model.Compte;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@WebService(serviceName = "BanqueWS", targetNamespace = "http://ws.banque.tn/")
public class BanqueService {

    // 1 euro = 3.35 dinars (taux fixe pour le TP)
    private static final double TAUX_EURO_DINAR = 3.35;

    private final List<Compte> comptes = new ArrayList<>();

    public BanqueService() {
        comptes.add(new Compte(1, 2500.0, new Date()));
        comptes.add(new Compte(2, 780.5, new Date()));
        comptes.add(new Compte(3, 14200.0, new Date()));
        comptes.add(new Compte(4, 320.75, new Date()));
    }

    @WebMethod(operationName = "convert")
    public double convert(@WebParam(name = "montant") double montant) {
        return montant * TAUX_EURO_DINAR;
    }

    @WebMethod(operationName = "getCompte")
    public Compte getCompte(@WebParam(name = "code") int code) {
        for (Compte c : comptes) {
            if (c.getCode() == code) {
                return c;
            }
        }
        return null;
    }

    @WebMethod(operationName = "getComptes")
    public List<Compte> getComptes() {
        return comptes;
    }
}
