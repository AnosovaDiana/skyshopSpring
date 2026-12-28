package org.skypro.skyshop.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;

import java.util.Collections;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BasketServiceTest {

    @Mock
    private ProductBasket productBasket;

    @Mock
    private StorageService storageService;

    @InjectMocks
    private BasketService basketService;

    @Test
    void addProduct_whenProductDoesNotExist_throwsNoSuchProductException() {
        UUID nonExistentId = UUID.randomUUID();
        when(storageService.getProductById(nonExistentId)).thenReturn(Optional.empty());
        assertThrows(NoSuchProductException.class, () -> basketService.addProduct(nonExistentId));
        verify(productBasket, never()).addProduct(any());
    }

    @Test
    void addProduct_whenProductExists_callsAddProductOnBasket() {
        UUID productId = UUID.randomUUID();
        Product milk = new SimpleProduct(productId, "Молоко", 80);
        when(storageService.getProductById(productId)).thenReturn(Optional.of(milk));

        basketService.addProduct(productId);

        verify(productBasket, times(1)).addProduct(productId);
    }


    @Test
    void getUserBasket_whenBasketIsEmpty_returnsEmptyUserBasket() {
        when(productBasket.getProducts()).thenReturn(Collections.emptyMap());

        UserBasket result = basketService.getUserBasket();

        assertTrue(result.getItems().isEmpty());
        assertEquals(0, result.getTotal());
    }

    @Test
    void getUserBasket_whenBasketHasProducts_returnsUserBasketWithCorrectTotal() {
        UUID milkId = UUID.randomUUID();
        UUID breadId = UUID.randomUUID();
        Product milk = new SimpleProduct(milkId, "Молоко", 80);
        Product bread = new SimpleProduct(breadId, "Хлеб", 45);

        when(productBasket.getProducts()).thenReturn(Map.of(milkId, 2, breadId, 1));
        when(storageService.getProductById(milkId)).thenReturn(Optional.of(milk));
        when(storageService.getProductById(breadId)).thenReturn(Optional.of(bread));

        UserBasket result = basketService.getUserBasket();

        assertEquals(2, result.getItems().size());
        assertEquals(205, result.getTotal());
    }
}