package tn.enicarthage.grpc.client;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;
import tn.enicarthage.grpc.stub.Banque;
import tn.enicarthage.grpc.stub.BanqueServiceGrpc;

import java.util.concurrent.CountDownLatch;

public class ClientClientStream {

    public static void main(String[] args) throws InterruptedException {
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 5555)
                .usePlaintext()
                .build();
        BanqueServiceGrpc.BanqueServiceStub stub = BanqueServiceGrpc.newStub(channel);
        CountDownLatch fin = new CountDownLatch(1);

        StreamObserver<Banque.ConvertRequest> requests = stub.performStream(new StreamObserver<>() {
            @Override
            public void onNext(Banque.ConvertResponse value) {
                System.out.println("Total envoye : " + value.getAmount() + " " + value.getCurrencyFrom());
                System.out.println("Total converti : " + value.getResult() + " " + value.getCurrencyTo());
            }

            @Override
            public void onError(Throwable t) {
                System.err.println(t.getMessage());
                fin.countDown();
            }

            @Override
            public void onCompleted() {
                fin.countDown();
            }
        });

        for (int i = 1; i <= 10; i++) {
            double montant = i * 100;
            requests.onNext(Banque.ConvertRequest.newBuilder()
                    .setCurrencyFrom("EUR")
                    .setCurrencyTo("TND")
                    .setAmount(montant)
                    .build());
            System.out.println("Envoi n°" + i + " : " + montant + " EUR");
            Thread.sleep(500);
        }
        requests.onCompleted();

        fin.await();
        channel.shutdown();
    }
}
