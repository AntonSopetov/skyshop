package org.skypro.skyshop.model.product;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;
import java.util.UUID;

public abstract class Product implements Searchable {
    protected final UUID id;
    protected final String productName;

    public Product(UUID id, String productName) {
        this.id = id;
        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Название продукта не может быть null или пустой строкой");
        }
        this.productName = productName;
    }

    @Override public UUID getId() { return id; }
    public String getProductName() { return productName; }

    @JsonIgnore
    @Override public String getSearchTerm() { return getProductName(); }
    @Override public String getType() { return "PRODUCT"; }
    @Override public String getName() { return getProductName(); }

    public abstract int getPrice();
    public abstract boolean isSpecial();
}
