package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StorageService {
    private final Map<UUID, Product> products;
    private final Map<UUID, Article> articles;

    public StorageService() {
        this.products = new HashMap<>();
        this.articles = new HashMap<>();
        fillTestData();
    }

    public Collection<Product> getAllProducts() {
        return products.values();
    }

    public Collection<Article> getAllArticles() {
        return articles.values();
    }

    private void fillTestData() {
        Product milk = new SimpleProduct(UUID.randomUUID(), "Молоко", 80);
        Product bread = new SimpleProduct(UUID.randomUUID(), "Хлеб", 45);
        Product coffee = new DiscountedProduct(UUID.randomUUID(), "Кофе", 70, 10);
        Product orange = new FixPriceProduct(UUID.randomUUID(), "Апельсин");

        products.put(milk.getId(), milk);
        products.put(bread.getId(), bread);
        products.put(coffee.getId(), coffee);
        products.put(orange.getId(), orange);

        Article coffeeArticle = new Article(
                UUID.randomUUID(),
                "Польза кофе",
                "Кофе бодрит и содержит антиоксиданты"
        );
        Article orangeArticle = new Article(
                UUID.randomUUID(),
                "Витамины в апельсинах",
                "Цитрусы содержат много витамина C"
        );

        articles.put(coffeeArticle.getId(), coffeeArticle);
        articles.put(orangeArticle.getId(), orangeArticle);

        }
    public Collection<Searchable> getAllSearchables() {
        List<Searchable> allSearchables = new ArrayList<>();
        allSearchables.addAll(products.values());
        allSearchables.addAll(articles.values());
        return allSearchables;
    }
    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(products.get(id));
    }
}