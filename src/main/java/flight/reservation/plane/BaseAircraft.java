package flight.reservation.plane;

import java.util.Map;

/**
 * Abstract base class for aircraft implementations
 * Handles common configuration loading logic
 */
public abstract class BaseAircraft implements Aircraft {
    protected final String model;
    protected final int passengerCapacity;
    protected final int crewCapacity;

    protected BaseAircraft(String model, Map<String, AircraftConfig> modelConfigs) {
        this.model = model;
        AircraftConfig config = modelConfigs.get(model);
        if (config == null) {
            throw new IllegalArgumentException(String.format("Model type '%s' is not recognized", model));
        }
        this.passengerCapacity = config.passengerCapacity;
        this.crewCapacity = config.crewCapacity;
    }

    @Override
    public String getModel() {
        return model;
    }

    @Override
    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    @Override
    public int getCrewCapacity() {
        return crewCapacity;
    }
}
