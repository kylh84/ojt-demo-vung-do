package com.r2s;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import com.r2s.service.FlashSaleOrderService;
import com.r2s.service.FlashSaleOrderService.CustomerRepository;
import com.r2s.service.FlashSaleOrderService.InventoryRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class FlashSaleOrderServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private InventoryRepository inventoryRepository;

    @InjectMocks
    private FlashSaleOrderService service;

    @Test
    void resolveBuyerNames_WhenMissing_ShouldReturnAnonymous() {
        when(customerRepository.findById(99L)).thenReturn(Optional.empty());
        List<String> names = service.resolveBuyerNames(List.of(99L));
        assertEquals(List.of("Anonymous"), names);
    }
}
