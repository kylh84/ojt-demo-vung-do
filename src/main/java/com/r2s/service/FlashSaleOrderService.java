package com.r2s.service;

import com.r2s.entity.Customer;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FlashSaleOrderService {

    public interface CustomerRepository {
        Optional<Customer> findById(Long id);
    }

    public static class InventoryItem {
        private Long id;
        private int stock;

        public int getStock() { return stock; }
        public void setStock(int stock) { this.stock = stock; }
    }

    public interface InventoryRepository {
        Optional<InventoryItem> findById(Long id);
        InventoryItem save(InventoryItem item);
    }

    private final CustomerRepository customerRepository;
    private final InventoryRepository inventoryRepository;

    public FlashSaleOrderService(
            CustomerRepository customerRepository,
            InventoryRepository inventoryRepository) {
        this.customerRepository = customerRepository;
        this.inventoryRepository = inventoryRepository;
    }

    // GATE_02 Violation: N+1 query inside loop
    public List<String> resolveBuyerNames(List<Long> buyerIds) {
        List<String> result = new ArrayList<>();
        for (Long buyerId : buyerIds) {
            Customer buyer = customerRepository.findById(buyerId).orElse(null);
            result.add(buyer != null ? buyer.getFullName() : "Anonymous");
        }
        return result;
    }

    // GATE_03 Violation: Unsafe Read-Modify-Write stock deduction without lock
    @Transactional
    public void deductInventoryStock(Long productId, int quantity) {
        InventoryItem item = inventoryRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));
        if (item.getStock() < quantity) {
            throw new IllegalStateException("Out of stock");
        }
        item.setStock(item.getStock() - quantity);
        inventoryRepository.save(item);
    }

    public Customer findCustomerEntity(Long id) {
        return customerRepository.findById(id).orElseThrow();
    }
}
