package tn.enicarthage.grpc.client;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;
import tn.enicarthage.grpc.stub.Banque;
import tn.enicarthage.grpc.stub.BanqueServiceGrpc;

import java.util.concurrent.CountDownLatch;

public class ClientServerStream {

    public static void main(String[] args) throws InterruptedException {
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 5555)
                .usePlaintext()
                .build();
        BanqueServiceGrpc.BanqueServiceStub stub = BanqueServiceGrpc.newStub(channel);
        CountDownLatch fin = new CountDownLatch(1);

        Banque.ConvertRequest request = Banque.ConvertRequest.newBuilder()
                .setCurrencyFrom("EUR")
                .setCurrencyTo("TND")
                .setAmount(500)
                .build();

        stub.getCurrencyStream(request, new StreamObserver<>() {
            int n = 1;

            @Override
            public void onNext(Banque.ConvertResponse value) {
                System.out.printf("Cotation %d : %.2f %s = %.3f %s%n", n++,
                        value.getAmount(), value.getCurrencyFrom(), value.getResult(), value.getCurrencyTo());
            }

            @Override
            public void onError(Throwable t) {
                System.err.println(t.getMessage());
                fin.countDown();
            }

            @Override
            public void onCompleted() {
                System.out.println("Fin du flux serveur.");
                fin.countDown();
            }
        });

        fin.await();
        channel.shutdown();
    }
}
