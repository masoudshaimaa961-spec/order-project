package com.example.order;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private PaymentGateway gateway;

    @InjectMocks
    private OrderService orderService;

    @Test
    void checkout_validOrderWithoutDiscount_chargesSubtotal() {
        when(gateway.charge("C-1", 60.0)).thenReturn(true);

        Order order = orderService.checkout("C-1", 2, 30.0);

        assertNotNull(order);
        assertEquals("C-1", order.getCustomerId());
        assertEquals("PAID", order.getStatus());
        verify(gateway).charge("C-1", 60.0);
    }

    @Test
    void checkout_subtotalGreaterThan100_appliesTenPercentDiscount() {
        when(gateway.charge("C-1", 180.0)).thenReturn(true);

        Order order = orderService.checkout("C-1", 2, 100.0);

        assertNotNull(order);
        assertEquals("PAID", order.getStatus());
        verify(gateway).charge("C-1", 180.0);
    }

    @Test
    void checkout_nonPositiveQuantity_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> orderService.checkout("C-1", 0, 20.0));
        verifyNoInteractions(gateway);
    }

    @Test
    void checkout_nonPositiveUnitPrice_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> orderService.checkout("C-1", 1, 0.0));
        verifyNoInteractions(gateway);
    }
@Test
    void checkout_declinedPayment_returnsFailedStatus() {
        when(gateway.charge("C-1", 60.0)).thenReturn(false);

        Order order = orderService.checkout("C-1", 2, 30.0);

        assertNotNull(order);
        assertEquals("FAILED", order.getStatus());
        verify(gateway).charge("C-1", 60.0);
    }

    @Test
    void checkout_blankCustomerId_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> orderService.checkout("   ", 2, 20.0));
        verifyNoInteractions(gateway);
    }

    @Test
    void checkout_negativeQuantity_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> orderService.checkout("C-1", -1, 20.0));
        verifyNoInteractions(gateway);
    }

    @Test
    void checkout_subtotalExactly100_doesNotApplyDiscount() {
        when(gateway.charge("C-1", 100.0)).thenReturn(true);

        Order order = orderService.checkout("C-1", 2, 50.0);

        assertNotNull(order);
        assertEquals("PAID", order.getStatus());
        verify(gateway).charge("C-1", 100.0);
    }
}


