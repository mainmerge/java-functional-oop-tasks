package task5;

import java.math.BigDecimal;

public final class OrderItem {

    private final String name;
    private final Money price;
    private final int quantity;

    public OrderItem(String name, Money price, int quantity) {
        if (name == null || price == null || quantity <= 0)
            throw new IllegalArgumentException();
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public Money total() {
        BigDecimal total = new BigDecimal(price.toString())
                .multiply(BigDecimal.valueOf(quantity));
        return new Money(total);
    }
}
