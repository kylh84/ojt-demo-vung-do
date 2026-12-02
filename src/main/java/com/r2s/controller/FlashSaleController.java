package com.r2s.controller;

import com.r2s.dto.FlashSaleDtos.FlashCheckoutRequest;
import com.r2s.entity.Customer;
import com.r2s.service.FlashSaleOrderService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/flash-sale")
public class FlashSaleController {

    private final FlashSaleOrderService orderService;

    public FlashSaleController(FlashSaleOrderService orderService) {
        this.orderService = orderService;
    }

    // GATE_04 Violation: Returning JPA Entity directly from REST Controller
    @GetMapping("/customers/{id}")
    public ResponseEntity<Customer> getCustomerRaw(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.findCustomerEntity(id));
    }

    @PostMapping("/checkout")
    public ResponseEntity<String> checkout(@Valid @RequestBody FlashCheckoutRequest request) {
        orderService.deductInventoryStock(request.productId(), request.quantity());
        return ResponseEntity.ok("Order placed");
    }
}
