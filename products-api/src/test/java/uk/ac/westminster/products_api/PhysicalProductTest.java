package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PhysicalProductTest {

    @Test
    void shouldApplyDiscountWithinAllowedRange() {
        PhysicalProduct monitor = new PhysicalProduct(1L, "Monitor", 249.99, 5.4, "60x40");

        monitor.applyDiscount(0.10);

        assertEquals(224.991, monitor.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldRejectDiscountBelowZero() {
        PhysicalProduct monitor = new PhysicalProduct(1L, "Monitor", 249.99, 5.4, "60x40");

        assertThrows(IllegalArgumentException.class, () -> monitor.applyDiscount(-0.01));
    }

    @Test
    void shouldRejectDiscountAboveTwentyPercent() {
        PhysicalProduct monitor = new PhysicalProduct(1L, "Monitor", 249.99, 5.4, "60x40");

        assertThrows(IllegalArgumentException.class, () -> monitor.applyDiscount(0.21));
    }
}