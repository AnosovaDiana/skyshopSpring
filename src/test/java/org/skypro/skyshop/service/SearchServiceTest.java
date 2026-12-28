package org.skypro.skyshop.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.SearchResult;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class SearchServiceTest {

    @Mock
    private StorageService storageService;

    @InjectMocks
    private SearchService searchService;


    @Test
    void search_whenStorageIsEmpty_returnsEmptyCollection() {
        when(storageService.getAllSearchables()).thenReturn(Collections.emptyList());

        Collection<SearchResult> results = searchService.search("Кофе");

        assertTrue(results.isEmpty());
    }

    @Test
    void search_whenNoMatchingObjects_returnsEmptyCollection() {

        Product milk = new SimpleProduct(UUID.randomUUID(), "Молоко", 80);
        Article article = new Article(UUID.randomUUID(), "Польза апельсинов", "Витамин C");
        when(storageService.getAllSearchables()).thenReturn(List.of(milk, article));

        Collection<SearchResult> results = searchService.search("Кофе");

        assertTrue(results.isEmpty());
    }

    @Test
    void search_whenMatchingObjectExists_returnsMatchingResult() {
        Product milk = new SimpleProduct(UUID.randomUUID(), "Молоко", 80);
        Product coffee = new SimpleProduct(UUID.randomUUID(), "Кофе", 150);
        when(storageService.getAllSearchables()).thenReturn(List.of(milk, coffee));

        Collection<SearchResult> results = searchService.search("Кофе");

        assertEquals(1, results.size());
        SearchResult found = results.iterator().next();
        assertEquals("Кофе", found.getName());
        assertEquals("PRODUCT", found.getContentType());
    }
}