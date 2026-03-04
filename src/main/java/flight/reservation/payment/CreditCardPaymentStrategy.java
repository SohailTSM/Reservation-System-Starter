package flight.reservation.payment;

import java.util.logging.Logger;

/**
 * Concrete Strategy for Credit Card Payment
 * Implements the PaymentStrategy interface for credit card transactions
 */
public class CreditCardPaymentStrategy implements PaymentStrategy {
    private static final Logger LOGGER = Logger.getLogger(CreditCardPaymentStrategy.class.getName());

    private final CreditCard creditCard;

    public CreditCardPaymentStrategy(CreditCard creditCard) {
        this.creditCard = creditCard;
    }

    @Override
    public boolean pay(double amount) throws IllegalStateException {
        if (!isValid()) {
            return false;
        }

        LOGGER.info("Paying " + amount + " using Credit Card.");
        double remainingAmount = creditCard.getAmount() - amount;

        if (remainingAmount < 0) {
            LOGGER.warning("Card limit reached - Balance: " + remainingAmount);
            throw new IllegalStateException("Card limit reached");
        }

        creditCard.setAmount(remainingAmount);
        return true;
    }

    @Override
    public boolean isValid() {
        return creditCard != null && creditCard.isValid();
    }
}
