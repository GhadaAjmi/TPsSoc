package tn.enicarthage.grpc.client;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;
import tn.enicarthage.grpc.stub.Banque;
import tn.enicarthage.grpc.stub.BanqueServiceGrpc;

import java.util.concurrent.CountDownLatch;

public class ClientAsynchrone {

    public static void main(String[] args) throws InterruptedException {
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 5555)
                .usePlaintext()
                .build();
        BanqueServiceGrpc.BanqueServiceStub stub = BanqueServiceGrpc.newStub(channel);
        CountDownLatch fin = new CountDownLatch(1);

        Banque.ConvertRequest request = Banque.ConvertRequest.newBuilder()
                .setCurrencyFrom("USD")
                .setCurrencyTo("EUR")
                .setAmount(1000)
                .build();

        stub.convert(request, new StreamObserver<>() {
            @Override
            public void onNext(Banque.ConvertResponse value) {
                System.out.println("Reponse recue :\n" + value);
            }

            @Override
            public void onError(Throwable t) {
                System.err.println(t.getMessage());
                fin.countDown();
            }

            @Override
            public void onCompleted() {
                System.out.println("Termine.");
                fin.countDown();
            }
        });

        System.out.println("Requete envoyee, le client n'est pas bloque...");
        fin.await();
        channel.shutdown();
    }
}
