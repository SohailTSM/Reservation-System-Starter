package flight.reservation.order;

import flight.reservation.Customer;
import flight.reservation.flight.ScheduledFlight;
import flight.reservation.payment.CreditCard;
import flight.reservation.payment.Paypal;
import flight.reservation.payment.PaymentStrategy;
import flight.reservation.payment.CreditCardPaymentStrategy;
import flight.reservation.payment.PayPalPaymentStrategy;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.logging.Logger;

public class FlightOrder extends Order {
    private static final Logger LOGGER = Logger.getLogger(FlightOrder.class.getName());

    private final List<ScheduledFlight> flights;
    private PaymentStrategy paymentStrategy;
    static List<String> noFlyList = Arrays.asList("Peter", "Johannes");

    public FlightOrder(List<ScheduledFlight> flights) {
        this.flights = flights;
    }

    public static List<String> getNoFlyList() {
        return noFlyList;
    }

    public List<ScheduledFlight> getScheduledFlights() {
        return flights;
    }

    /**
     * Set the payment strategy to be used for order processing
     * 
     * @param paymentStrategy The payment strategy
     */
    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    private boolean isOrderValid(Customer customer, List<String> passengerNames, List<ScheduledFlight> flights) {
        boolean valid = true;
        valid = valid && !noFlyList.contains(customer.getName());
        valid = valid && passengerNames.stream().noneMatch(passenger -> noFlyList.contains(passenger));
        valid = valid && flights.stream().allMatch(scheduledFlight -> {
            try {
                return scheduledFlight.getAvailableCapacity() >= passengerNames.size();
            } catch (NoSuchFieldException e) {
                e.printStackTrace();
                return false;
            }
        });
        return valid;
    }

    public boolean processOrderWithCreditCardDetail(String number, Date expirationDate, String cvv)
            throws IllegalStateException {
        CreditCard creditCard = new CreditCard(number, expirationDate, cvv);
        return processOrderWithCreditCard(creditCard);
    }

    public boolean processOrderWithCreditCard(CreditCard creditCard) throws IllegalStateException {
        if (isClosed()) {
            // Payment is already proceeded
            return true;
        }
        // validate payment information
        if (!cardIsPresentAndValid(creditCard)) {
            throw new IllegalStateException("Payment information is not set or not valid.");
        }

        setPaymentStrategy(new CreditCardPaymentStrategy(creditCard));
        return processOrder();
    }

    private boolean cardIsPresentAndValid(CreditCard card) {
        return card != null && card.isValid();
    }

    public boolean processOrderWithPayPal(String email, String password) throws IllegalStateException {
        if (isClosed()) {
            // Payment is already proceeded
            return true;
        }
        // validate payment information
        if (email == null || password == null || !email.equals(Paypal.DATA_BASE.get(password))) {
            throw new IllegalStateException("Payment information is not set or not valid.");
        }

        setPaymentStrategy(new PayPalPaymentStrategy(email, password));
        return processOrder();
    }

    /**
     * Process order using the set payment strategy
     * 
     * @return true if payment successful, false otherwise
     * @throws IllegalStateException if payment validation fails
     */
    private boolean processOrder() throws IllegalStateException {
        if (paymentStrategy == null) {
            LOGGER.warning("No payment strategy set");
            return false;
        }

        boolean paymentSuccess = paymentStrategy.pay(this.getPrice());
        if (paymentSuccess) {
            this.setClosed();
        }
        return paymentSuccess;
    }
}
