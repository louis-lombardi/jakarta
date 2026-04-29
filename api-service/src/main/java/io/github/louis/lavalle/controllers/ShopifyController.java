package io.github.louis.lavalle.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.web.bind.annotation.RequestParam;
import io.github.louis.lavalle.grpc.inventory.ReserveRequest;
import io.github.louis.lavalle.grpc.inventory.ReserveResponse;
import io.github.louis.lavalle.grpc.inventory.ReserveRequest;
import io.github.louis.lavalle.grpc.inventory.ReserveResponse;
import io.github.louis.lavalle.grpc.inventory.CancelRequest;
import io.github.louis.lavalle.grpc.inventory.CancelResponse;
import io.github.louis.lavalle.grpc.inventory.InventoryServiceGrpc;
import io.github.louis.lavalle.grpc.payment.ChargeRequest;
import io.github.louis.lavalle.grpc.payment.ChargeResponse;
import io.github.louis.lavalle.grpc.payment.PaymentServiceGrpc;

@RestController
@RequestMapping("/shopify")
public class ShopifyController {

    @GrpcClient("inventory")
    private InventoryServiceGrpc.InventoryServiceBlockingStub inventoryClient;

    @GrpcClient("payment")
    private PaymentServiceGrpc.PaymentServiceBlockingStub paymentClient;

    public ShopifyController() {
    }

    @PostMapping("/buy")
    public String buy(@RequestParam String userEmail, @RequestParam String productName, @RequestParam int productAmount) {
        ReserveRequest reserveRequest = ReserveRequest.newBuilder()
            .setProductName(productName)
            .setQuantity(productAmount)
            .build();
        ReserveResponse reserveResponse = inventoryClient.reserve(reserveRequest);
        if (!reserveResponse.getSuccess()) {
            return "Product not available";
        }
        Double totalPrice = reserveResponse.getPrice();
        ChargeRequest chargeRequest = ChargeRequest.newBuilder()
            .setEmail(userEmail)
            .setAmount(totalPrice)
            .build();
        ChargeResponse chargeResponse = paymentClient.charge(chargeRequest);
        if (!chargeResponse.getSuccess()) {
            CancelRequest cancelRequest = CancelRequest.newBuilder()
            .setProductName(productName)
            .setQuantity(productAmount)
            .build();
            CancelResponse cancelResponse = inventoryClient.cancel(cancelRequest);
            return "Unsufficient balance (" + totalPrice + ") needed";
        }
        return "Product bought";
    }
}




