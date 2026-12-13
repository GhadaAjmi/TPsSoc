package tn.enicarthage.grpc.client;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;
import tn.enicarthage.grpc.stub.Banque;
import tn.enicarthage.grpc.stub.BanqueServiceGrpc;

import java.util.concurrent.CountDownLatch;

public class ClientFullStream {

    public static void main(String[] args) throws InterruptedException {
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 5555)
                .usePlaintext()
                .build();
        BanqueServiceGrpc.BanqueServiceStub stub = BanqueServiceGrpc.newStub(channel);
        CountDownLatch fin = new CountDownLatch(1);

        StreamObserver<Banque.ConvertRequest> requests = stub.fullCurrencyStream(new StreamObserver<>() {
            @Override
            public void onNext(Banque.ConvertResponse value) {
                System.out.printf("  <- %.2f %s = %.3f %s%n",
                        value.getAmount(), value.getCurrencyFrom(), value.getResult(), value.getCurrencyTo());
            }

            @Override
            public void onError(Throwable t) {
                System.err.println(t.getMessage());
                fin.countDown();
            }

            @Override
            public void onCompleted() {
                System.out.println("Fin du flux bidirectionnel.");
                fin.countDown();
            }
        });

        String[] devises = {"EUR", "USD", "GBP"};
        for (int i = 0; i < 9; i++) {
            String from = devises[i % devises.length];
            double montant = 50 + i * 25;
            System.out.println("-> " + montant + " " + from);
            requests.onNext(Banque.ConvertRequest.newBuilder()
                    .setCurrencyFrom(from)
                    .setCurrencyTo("TND")
                    .setAmount(montant)
                    .build());
            Thread.sleep(700);
        }
        requests.onCompleted();

        fin.await();
        channel.shutdown();
    }
}
