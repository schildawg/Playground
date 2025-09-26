package org.schildawg.coding;

import lombok.Getter;
import lombok.ToString;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

/**
 * Coin entity.
 */
@ToString
public final class Coin implements Comparable<Coin> {
    @Getter
    private final int value;

    @Getter
    private final String name;

    public Coin(final int value, final String name) {
        if (value <= 0) {
            throw new IllegalArgumentException("value must be greater than 0.");
        }
        if (name == null || "".equals(name)) {
            throw new IllegalArgumentException("name must not be null or blank.");
        }

        this.value = value;
        this.name = name;
    }

    /**
     * Calculates number of coins in an amount.
     * @param amount in cents.
     * @return number of coins
     */
    public int calculateNumberOfCoins(int amount) {
        return amount / value;
    }

    /**
     * Calculates total amount from amount.
     * @param numberOfCoins number of coins.
     * @return amount in cents.
     */
    public int calculateTotalAmount(int numberOfCoins) {
        return value * numberOfCoins;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Coin coin = (Coin) o;
        return value == coin.value && Objects.equals(name, coin.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value, name);
    }

    @Override
    public int compareTo(@NotNull Coin o) {
        return Integer.compare(value, o.value) ;
    }
}
