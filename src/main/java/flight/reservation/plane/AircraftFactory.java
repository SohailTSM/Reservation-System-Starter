package flight.reservation.plane;

/**
 * Factory Pattern for Aircraft Creation
 * Centralizes aircraft creation logic and validation
 */
public class AircraftFactory {

    /**
     * Create a passenger plane with the specified model
     * 
     * @param model The model identifier
     * @return PassengerPlane instance
     * @throws IllegalArgumentException if model is not recognized
     */
    public static PassengerPlane createPassengerPlane(String model) throws IllegalArgumentException {
        return new PassengerPlane(model);
    }

    /**
     * Create a helicopter with the specified model
     * 
     * @param model The model identifier
     * @return Helicopter instance
     * @throws IllegalArgumentException if model is not recognized
     */
    public static Helicopter createHelicopter(String model) throws IllegalArgumentException {
        return new Helicopter(model);
    }

    /**
     * Create a passenger drone with the specified model
     * 
     * @param model The model identifier
     * @return PassengerDrone instance
     * @throws IllegalArgumentException if model is not recognized
     */
    public static PassengerDrone createPassengerDrone(String model) throws IllegalArgumentException {
        return new PassengerDrone(model);
    }

    /**
     * Create an aircraft based on type and model
     * 
     * @param type  The type of aircraft: "plane", "helicopter", or "drone"
     * @param model The model identifier
     * @return Aircraft instance
     * @throws IllegalArgumentException if type or model is not recognized
     */
    public static Aircraft createAircraft(String type, String model) throws IllegalArgumentException {
        if (type == null || model == null) {
            throw new IllegalArgumentException("Type and model cannot be null");
        }

        switch (type.toLowerCase()) {
            case "plane":
            case "passengerplane":
                return createPassengerPlane(model);
            case "helicopter":
            case "heli":
                return createHelicopter(model);
            case "drone":
            case "passengerdrone":
                return createPassengerDrone(model);
            default:
                throw new IllegalArgumentException(String.format("Aircraft type '%s' is not recognized", type));
        }
    }
}
