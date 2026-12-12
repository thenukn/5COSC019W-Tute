package uk.ac.westminster.products_api.repository;

import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.Product;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InMemoryProductRepositoryTests {

    private final InMemoryProductRepository repository = new InMemoryProductRepository();

    @Test
    void assignsIdsAndReturnsSavedProduct() {
        Product product = new DigitalProduct(null, "Test E-book", 12.50,
                "/downloads/test.pdf", 2.0);

        assertSame(product, repository.save(product));
        assertEquals(3L, product.getId());
        assertEquals(product, repository.findById(3L).orElseThrow());
    }

    @Test
    void savesExistingIdAsAnUpdate() {
        Product replacement = new DigitalProduct(1L, "Updated title", 10.00,
                "/downloads/updated.pdf", 1.0);

        repository.save(replacement);

        assertSame(replacement, repository.findById(1L).orElseThrow());
        assertEquals("Updated title", repository.findById(1L).orElseThrow().getName());
    }

    @Test
    void findAllReturnsACopyOfTheStoredProducts() {
        List<Product> products = repository.findAll();

        products.clear();

        assertEquals(2, repository.findAll().size());
    }

    @Test
    void deleteRemovesAProductAndMissingIdsAreEmpty() {
        repository.delete(1L);

        assertTrue(repository.findById(1L).isEmpty());
        assertEquals(1, repository.findAll().size());
    }
}