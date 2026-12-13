package uk.ac.westminster.products_api.repository;

import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InMemoryProductRepositoryTest {

    private InMemoryProductRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryProductRepository();
    }

    @Test
    void shouldAssignIdWhenSavingNewProduct() {
        Product product = new DigitalProduct(null, "Test E-book", 12.50,
                "/downloads/test.pdf", 2.0);

        Product saved = repository.save(product);

        assertSame(product, saved);
        assertNotNull(saved.getId());
        assertSame(product, repository.findById(saved.getId()).orElseThrow());
    }

    @Test
    void shouldReplaceProductWhenIdAlreadyExists() {
        Product replacement = new DigitalProduct(1L, "Updated title", 10.00,
                "/downloads/updated.pdf", 1.0);

        repository.save(replacement);

        assertSame(replacement, repository.findById(1L).orElseThrow());
        assertEquals("Updated title", repository.findById(1L).orElseThrow().getName());
    }

    @Test
    void shouldReturnCopyWhenFindingAllProducts() {
        List<Product> products = repository.findAll();

        products.clear();

        assertEquals(2, repository.findAll().size());
    }

    @Test
    void shouldReturnEmptyWhenIdDoesNotExist() {
        assertTrue(repository.findById(999L).isEmpty());
    }

    @Test
    void shouldDeleteProductWhenItExists() {
        repository.delete(1L);

        assertTrue(repository.findById(1L).isEmpty());
        assertEquals(1, repository.findAll().size());
    }
}