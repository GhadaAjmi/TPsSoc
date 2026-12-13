package tn.enicarthage.client;

import tn.enicarthage.proxy.BanqueService;
import tn.enicarthage.proxy.BanqueWS;
import tn.enicarthage.proxy.Compte;

import java.util.List;

public class ClientBanque {

    public static void main(String[] args) {
        // le serveur BanqueSOAP doit etre demarre avant
        BanqueService stub = new BanqueWS().getBanqueServicePort();

        double montant = 150;
        System.out.println(montant + " EUR = " + stub.convert(montant) + " TND");

        System.out.println("\n--- Compte n°2 ---");
        Compte c = stub.getCompte(2);
        if (c != null) {
            afficher(c);
        }

        System.out.println("\n--- Liste des comptes ---");
        List<Compte> comptes = stub.getComptes();
        for (Compte cp : comptes) {
            afficher(cp);
        }
    }

    private static void afficher(Compte c) {
        System.out.println("Code : " + c.getCode()
                + " | Solde : " + c.getSolde()
                + " | Date creation : " + c.getDateCreation());
    }
}
