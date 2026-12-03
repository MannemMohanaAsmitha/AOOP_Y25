
public class Money {

    private final long amountInPaise;
    private final String currency;

    public Money(long amountInPaise, String currency) {
        if (currency == null || currency.isBlank()) {
            throw new IllegalArgumentException("Invalid currency");
        }

        this.amountInPaise = amountInPaise;
        this.currency = currency;
    }

    public Money add(Money other) {
        checkCurrency(other);
        return new Money(
            Math.addExact(amountInPaise, other.amountInPaise),
            currency
        );
    }

    public Money subtract(Money other) {
        checkCurrency(other);
        return new Money(
            Math.subtractExact(amountInPaise, other.amountInPaise),
            currency
        );
    }

    public boolean isPositive() {
        return amountInPaise > 0;
    }

    private void checkCurrency(Money other) {
        if (other == null || !currency.equals(other.currency)) {
            throw new IllegalArgumentException("Currency mismatch");
        }
    }

    public long getAmountInPaise() {
        return amountInPaise;
    }

    public String getCurrency() {
        return currency;
    }
}
