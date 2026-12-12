package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@AutoConfigureMockMvc
class ProductApiIntegrationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void exposesSeedProductsAndKeepsPostedProductsInTheSharedRepository() throws Exception {
        String initialList = mockMvc.perform(get("/products"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        assertTrue(initialList.contains("Clean Code (E-book)"));
        assertTrue(initialList.contains("27-inch Monitor"));

        mockMvc.perform(get("/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Clean Code (E-book)"));
        mockMvc.perform(get("/products/search").param("name", "Monitor"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("27-inch Monitor"));
        mockMvc.perform(get("/products/summaries"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0]").value("Digital: Clean Code (E-book) | Download: /downloads/clean-code.pdf"));

        mockMvc.perform(post("/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Integration Test E-book","price":12.50,"downloadUrl":"/downloads/integration-test.pdf","fileSizeMB":2.0}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(3));

        String updatedList = mockMvc.perform(get("/products"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();
        assertTrue(updatedList.contains("Integration Test E-book"));

        mockMvc.perform(delete("/products/3"))
                .andExpect(status().isOk());
        mockMvc.perform(get("/products/3"))
                .andExpect(status().isNotFound());
    }

    @Test
    void missingProductReturnsJsonNotFoundResponse() throws Exception {
        mockMvc.perform(get("/products/999"))
                .andExpect(status().isNotFound())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.error").value("Product with id 999 was not found"));
    }
}