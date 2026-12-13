package tn.enicarthage.grpc.client;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import tn.enicarthage.grpc.stub.Banque;
import tn.enicarthage.grpc.stub.BanqueServiceGrpc;

public class ClientBloquant {

    public static void main(String[] args) {
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 5555)
                .usePlaintext()
                .build();

        BanqueServiceGrpc.BanqueServiceBlockingStub stub = BanqueServiceGrpc.newBlockingStub(channel);

        Banque.ConvertRequest request = Banque.ConvertRequest.newBuilder()
                .setCurrencyFrom("EUR")
                .setCurrencyTo("TND")
                .setAmount(250)
                .build();

        Banque.ConvertResponse response = stub.convert(request);
        System.out.println(response);

        channel.shutdown();
    }
}
