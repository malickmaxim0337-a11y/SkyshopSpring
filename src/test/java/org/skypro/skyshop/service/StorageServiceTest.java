package org.skypro.skyshop.service;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class StorageServiceTest {

    private final StorageService storageService = new StorageService();

    @Test
    void getAllProductsReturnsNotEmptyCollection() {
        assertThat(storageService.getAllProducts()).isNotEmpty();
    }

    @Test
    void getAllArticlesReturnsNotEmptyCollection() {
        assertThat(storageService.getAllArticles()).isNotEmpty();
    }

    @Test
    void getProductByIdReturnsEmptyForUnknownId() {
        assertThat(storageService.getProductById(UUID.randomUUID())).isEmpty();
    }

    @Test
    void getProductByIdReturnsProductForExistingId() {
        UUID existingId = storageService.getAllProducts().iterator().next().getId();
        assertThat(storageService.getProductById(existingId)).isPresent();
    }
}
