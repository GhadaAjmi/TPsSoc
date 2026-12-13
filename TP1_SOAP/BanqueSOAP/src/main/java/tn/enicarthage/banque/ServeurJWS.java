package tn.enicarthage.banque;

import jakarta.xml.ws.Endpoint;
import tn.enicarthage.banque.service.BanqueService;

public class ServeurJWS {

    public static void main(String[] args) {
        String url = "http://localhost:8081/BanqueWS";
        Endpoint.publish(url, new BanqueService());
        System.out.println("Web service SOAP deploye sur " + url);
        System.out.println("WSDL : " + url + "?wsdl");
    }
}
