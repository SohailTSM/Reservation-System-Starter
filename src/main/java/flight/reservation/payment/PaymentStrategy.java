package flight.reservation.payment;

/**
 * Strategy Pattern Interface for Payment Processing
 * Defines the contract for all payment methods
 */
public interface PaymentStrategy {

    /**
     * Process payment for the given amount
     * 
     * @param amount The amount to be paid
     * @return true if payment is successful, false otherwise
     * @throws IllegalStateException if payment validation fails
     */
    boolean pay(double amount) throws IllegalStateException;

    /**
     * Validate if the payment method is properly configured and valid
     * 
     * @return true if payment method is valid, false otherwise
     */
    boolean isValid();
}
