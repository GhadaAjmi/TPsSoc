package tn.enicarthage.grpc.server;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import tn.enicarthage.grpc.service.BanqueGrpcService;

import java.io.IOException;

public class GrpcServer {

    public static final int PORT = 5555;

    public static void main(String[] args) throws IOException, InterruptedException {
        Server server = ServerBuilder.forPort(PORT)
                .addService(new BanqueGrpcService())
                .build();
        server.start();
        System.out.println("Serveur gRPC demarre sur le port " + PORT);

        Runtime.getRuntime().addShutdownHook(new Thread(server::shutdown));
        server.awaitTermination();
    }
}
