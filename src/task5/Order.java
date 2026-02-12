package task5;

import java.util.*;

public final class Order {

    private final List<OrderItem> items;

    public Order(List<OrderItem> items) {
        if (items == null || items.isEmpty())
            throw new IllegalArgumentException();
        this.items = List.copyOf(items);
    }

    public Money total() {
        return items.stream()
                .map(OrderItem::total)
                .reduce(new Money(java.math.BigDecimal.ZERO), Money::add);
    }
}

