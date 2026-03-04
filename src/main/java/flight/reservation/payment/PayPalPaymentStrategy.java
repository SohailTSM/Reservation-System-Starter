package flight.reservation.payment;

import java.util.logging.Logger;

/**
 * Concrete Strategy for PayPal Payment
 * Implements the PaymentStrategy interface for PayPal transactions
 */
public class PayPalPaymentStrategy implements PaymentStrategy {
    private static final Logger LOGGER = Logger.getLogger(PayPalPaymentStrategy.class.getName());

    private final String email;
    private final String password;

    public PayPalPaymentStrategy(String email, String password) {
        this.email = email;
        this.password = password;
    }

    @Override
    public boolean pay(double amount) throws IllegalStateException {
        if (!isValid()) {
            return false;
        }

        LOGGER.info("Paying " + amount + " using PayPal.");
        return true;
    }

    @Override
    public boolean isValid() {
        return email != null && password != null && email.equals(Paypal.DATA_BASE.get(password));
    }
}
