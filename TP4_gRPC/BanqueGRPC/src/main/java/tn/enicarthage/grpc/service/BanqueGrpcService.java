package tn.enicarthage.grpc.service;

import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import tn.enicarthage.grpc.stub.Banque;
import tn.enicarthage.grpc.stub.BanqueServiceGrpc;

import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

public class BanqueGrpcService extends BanqueServiceGrpc.BanqueServiceImplBase {

    // valeur de chaque devise en dinars
    private static final Map<String, Double> TAUX = Map.of(
            "TND", 1.0,
            "EUR", 3.35,
            "USD", 3.10,
            "GBP", 3.95
    );

    private double convertir(String from, String to, double amount) {
        Double tFrom = TAUX.get(from.toUpperCase());
        Double tTo = TAUX.get(to.toUpperCase());
        if (tFrom == null || tTo == null) {
            throw new IllegalArgumentException("Devise non supportee : " + from + " / " + to);
        }
        return amount * tFrom / tTo;
    }

    private Banque.ConvertResponse reponse(Banque.ConvertRequest req, double result) {
        return Banque.ConvertResponse.newBuilder()
                .setCurrencyFrom(req.getCurrencyFrom())
                .setCurrencyTo(req.getCurrencyTo())
                .setAmount(req.getAmount())
                .setResult(result)
                .build();
    }

    // 1) unaire : une requete -> une reponse
    @Override
    public void convert(Banque.ConvertRequest request, StreamObserver<Banque.ConvertResponse> responseObserver) {
        try {
            double result = convertir(request.getCurrencyFrom(), request.getCurrencyTo(), request.getAmount());
            responseObserver.onNext(reponse(request, result));
            responseObserver.onCompleted();
        } catch (IllegalArgumentException e) {
            responseObserver.onError(Status.INVALID_ARGUMENT.withDescription(e.getMessage()).asRuntimeException());
        }
    }

    // 2) server streaming : le serveur envoie 10 cotations (une par seconde)
    @Override
    public void getCurrencyStream(Banque.ConvertRequest request, StreamObserver<Banque.ConvertResponse> responseObserver) {
        final double base;
        try {
            base = convertir(request.getCurrencyFrom(), request.getCurrencyTo(), request.getAmount());
        } catch (IllegalArgumentException e) {
            responseObserver.onError(Status.INVALID_ARGUMENT.withDescription(e.getMessage()).asRuntimeException());
            return;
        }
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            int compteur = 0;

            @Override
            public void run() {
                // petite variation aleatoire du cours (+/- 2%)
                double variation = 1 + (Math.random() - 0.5) * 0.04;
                responseObserver.onNext(reponse(request, base * variation));
                compteur++;
                if (compteur == 10) {
                    responseObserver.onCompleted();
                    timer.cancel();
                }
            }
        }, 0, 1000);
    }

    // 3) client streaming : le client envoie plusieurs montants, le serveur renvoie le total converti
    @Override
    public StreamObserver<Banque.ConvertRequest> performStream(StreamObserver<Banque.ConvertResponse> responseObserver) {
        return new StreamObserver<>() {
            double totalAmount = 0;
            double totalResult = 0;
            String from = "";
            String to = "";

            @Override
            public void onNext(Banque.ConvertRequest req) {
                from = req.getCurrencyFrom();
                to = req.getCurrencyTo();
                totalAmount += req.getAmount();
                totalResult += convertir(from, to, req.getAmount());
            }

            @Override
            public void onError(Throwable t) {
                System.err.println("Erreur client stream : " + t.getMessage());
            }

            @Override
            public void onCompleted() {
                responseObserver.onNext(Banque.ConvertResponse.newBuilder()
                        .setCurrencyFrom(from)
                        .setCurrencyTo(to)
                        .setAmount(totalAmount)
                        .setResult(totalResult)
                        .build());
                responseObserver.onCompleted();
            }
        };
    }

    // 4) bidirectionnel : chaque requete recue donne lieu a une reponse immediate
    @Override
    public StreamObserver<Banque.ConvertRequest> fullCurrencyStream(StreamObserver<Banque.ConvertResponse> responseObserver) {
        return new StreamObserver<>() {
            @Override
            public void onNext(Banque.ConvertRequest req) {
                double result = convertir(req.getCurrencyFrom(), req.getCurrencyTo(), req.getAmount());
                responseObserver.onNext(reponse(req, result));
            }

            @Override
            public void onError(Throwable t) {
                System.err.println("Erreur full stream : " + t.getMessage());
            }

            @Override
            public void onCompleted() {
                responseObserver.onCompleted();
            }
        };
    }
}
