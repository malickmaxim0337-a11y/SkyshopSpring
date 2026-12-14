package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.*;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StorageService {
    private final Map<UUID, Product> productMap;
    private final Map<UUID, Article> articleMap;

    public StorageService() {
        this.productMap = new HashMap<>();
        this.articleMap = new HashMap<>();
        initTestData();
    }

    private void initTestData() {
        Product apple = new SimpleProduct(UUID.randomUUID(), "Яблоко", 50);
        Product bread = new DiscountedProduct(UUID.randomUUID(), "Хлеб", 40, 20);
        Product milk = new FixPriceProduct(UUID.randomUUID(), "Молоко");

        productMap.put(apple.getId(), apple);
        productMap.put(bread.getId(), bread);
        productMap.put(milk.getId(), milk);

        Article art1 = new Article(UUID.randomUUID(), "Польза яблок", "В яблоках много витаминов.");
        Article art2 = new Article(UUID.randomUUID(), "Как выбрать хлеб", "Смотрите на срок годности.");

        articleMap.put(art1.getId(), art1);
        articleMap.put(art2.getId(), art2);
    }

    public Collection<Product> getAllProducts() {
        return productMap.values();
    }

    public Collection<Article> getAllArticles() {
        return articleMap.values();
    }

    public Collection<Searchable> getAllSearchables() {
        List<Searchable> all = new ArrayList<>();
        all.addAll(productMap.values());
        all.addAll(articleMap.values());
        return all;
    }

    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(productMap.get(id));
    }
}