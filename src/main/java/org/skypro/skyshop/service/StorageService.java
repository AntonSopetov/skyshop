package org.skypro.skyshop.service;

import org.skypro.skyshop.model.product.*;
import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class StorageService {
    private final Map<UUID, Product> products;
    private final Map<UUID, Article> articles;

    public StorageService() {
        products = new HashMap<>();
        articles = new HashMap<>();
        initTestData();
    }

    private void initTestData() {
        UUID phoneId = UUID.randomUUID();
        products.put(phoneId, new SimpleProduct(phoneId, "Телефон", 50_000));

        UUID compId = UUID.randomUUID();
        products.put(compId, new DiscountedProduct(compId, "Компьютер", 150_000, 20));

        UUID carId = UUID.randomUUID();
        products.put(carId, new FixPriceProduct(carId, "Машина"));

        UUID art1Id = UUID.randomUUID();
        articles.put(art1Id, new Article(art1Id, "О телефонах", "Телефоны бывают разные..."));

        UUID art2Id = UUID.randomUUID();
        articles.put(art2Id, new Article(art2Id, "Компьютеры", "Мощные машины для работы"));
    }

    public Collection<Product> getAllProducts() { return products.values(); }
    public Collection<Article> getAllArticles() { return articles.values(); }

    public Collection<Searchable> getAllSearchables() {
        List<Searchable> all = new ArrayList<>();
        all.addAll(products.values());
        all.addAll(articles.values());
        return all;
    }

    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(products.get(id));
    }
}
