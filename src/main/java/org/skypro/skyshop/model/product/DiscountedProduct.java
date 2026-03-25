package org.skypro.skyshop.model.product;

import java.util.UUID;

public class DiscountedProduct extends Product {
    private final int price;
    private final int discountPercent;

    public DiscountedProduct(UUID id, String name, int price, int discountPercent) {
        super(id, name);
        if (price <= 0) throw new IllegalArgumentException("Цена должна быть > 0");
        if (discountPercent < 0 || discountPercent > 100)
            throw new IllegalArgumentException("Скидка 0-100%");
        this.price = price;
        this.discountPercent = discountPercent;
    }

    @Override public int getPrice() {
        return price - (price * discountPercent / 100);
    }
    @Override public boolean isSpecial() { return true; }
}
