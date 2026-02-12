package task5;

import java.math.BigDecimal;
import java.util.Objects;

public final class Money {

    private final BigDecimal value;

    public Money(BigDecimal value) {
        if (value == null || value.signum() < 0)
            throw new IllegalArgumentException("Invalid money");
        this.value = value;
    }

    public Money add(Money other) {
        return new Money(this.value.add(other.value));
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Money m && value.equals(m.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value.toString();
    }
}
