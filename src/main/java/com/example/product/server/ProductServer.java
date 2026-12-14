package com.example.product.server;

import com.example.product.repository.ProductRepository;
import io.grpc.Server;
import io.grpc.ServerBuilder;
import java.io.IOException;

public class ProductServer {
    public static void main(String[] args) throws IOException, InterruptedException {
        int port = 9090;
        ProductRepository repository = new ProductRepository();
        Server server = ServerBuilder.forPort(port)
                .addService(new ProductServiceImpl(repository))
                .build();

        server.start();
        System.out.println("ProductServer started on localhost:" + port);

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("Shutting down gRPC server...");
            server.shutdown();
        }));

        server.awaitTermination();
    }
}