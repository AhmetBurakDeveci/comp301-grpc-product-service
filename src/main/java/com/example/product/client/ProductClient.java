
package com.example.product.client;

import com.example.product.*;
        import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;

import java.util.Iterator;
import java.util.concurrent.TimeUnit;

public class ProductClient {

    public static void main(String[] args) throws Exception {
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("localhost", 9090)
                .usePlaintext()
                .build();

        try {
            ProductServiceGrpc.ProductServiceBlockingStub blockingStub =
                    ProductServiceGrpc.newBlockingStub(channel);


            System.out.println("=== 4.1: Unary GetProduct Calls ===");
            int[] existingIds = {101, 103, 107};
            for (int id : existingIds) {
                Product product = blockingStub.getProduct(
                        ProductRequest.newBuilder().setProductId(id).build()
                );
                printProduct(product);
            }


            System.out.println("\n=== 4.1: GetAvailableProducts ===");
            ProductListResponse availableResponse = blockingStub.getAvailableProducts(
                    ProductListRequest.newBuilder().build()
            );
            for (Product product : availableResponse.getProductsList()) {
                printProduct(product);
            }


            System.out.println("\n=== 4.2: Error Handling (NOT_FOUND) ===");
            try {
                blockingStub.getProduct(ProductRequest.newBuilder().setProductId(999).build());
            } catch (StatusRuntimeException e) {
                System.out.println("Caught expected exception! Status: " + e.getStatus().getCode()
                        + " - Description: " + e.getStatus().getDescription());
                if (e.getStatus().getCode() == Status.Code.NOT_FOUND) {
                    System.out.println("Verified: Status is NOT_FOUND.");
                }
            }


            System.out.println("\n=== 4.3: Deadline Check (2 Seconds) ===");
            try {
                Product productWithDeadline = blockingStub
                        .withDeadlineAfter(2, TimeUnit.SECONDS)
                        .getProduct(ProductRequest.newBuilder().setProductId(101).build());
                System.out.println("Call succeeded within deadline: " + productWithDeadline.getName());
            } catch (StatusRuntimeException e) {
                if (e.getStatus().getCode() == Status.Code.DEADLINE_EXCEEDED) {
                    System.out.println("Verified: Status is DEADLINE_EXCEEDED!");
                } else {
                    System.out.println("Unexpected RPC error: " + e.getStatus());
                }
            }


            System.out.println("\n=== 4.4: Server Streaming (StreamProducts) ===");
            Iterator<Product> productStream = blockingStub.streamProducts(
                    ProductListRequest.newBuilder().build()
            );
            while (productStream.hasNext()) {
                Product streamedProduct = productStream.next();
                System.out.print("[Streamed] ");
                printProduct(streamedProduct);
            }


            System.out.println("\n=== 5.1: Protobuf Serialization & Deserialization ===");
            ProductRequest request = ProductRequest.newBuilder()
                    .setProductId(150)
                    .build();
            byte[] data = request.toByteArray();

            System.out.print("Serialized Hex (ID=150): ");
            for (byte value : data) {
                System.out.printf("%02X ", value & 0xFF);
            }
            System.out.println();

            ProductRequest decoded = ProductRequest.parseFrom(data);
            System.out.println("Deserialized productId: " + decoded.getProductId());

        } finally {

            channel.shutdown().awaitTermination(5, TimeUnit.SECONDS);
            System.out.println("\nChannel closed gracefully.");
        }
    }

    private static void printProduct(Product product) {
        System.out.printf("ID: %d | Name: %s | Category: %s | Price: $%.2f | Available: %b | Rating: %.1f%n",
                product.getProductId(),
                product.getName(),
                product.getCategory(),
                product.getPrice(),
                product.getAvailable(),
                product.getRating());
    }
}