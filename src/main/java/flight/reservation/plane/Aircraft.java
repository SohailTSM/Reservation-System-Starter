package flight.reservation.plane;

/**
 * Adapter Pattern Interface for Aircraft
 * Provides a uniform interface for all aircraft types
 */
public interface Aircraft {
    
    /**
     * Get the model identifier of the aircraft
     * @return The model string
     */
    String getModel();
    
    /**
     * Get the passenger capacity of the aircraft
     * @return The number of passengers the aircraft can carry
     */
    int getPassengerCapacity();
    
    /**
     * Get the crew capacity of the aircraft
     * @return The number of crew members required for operation
     */
    int getCrewCapacity();
}
