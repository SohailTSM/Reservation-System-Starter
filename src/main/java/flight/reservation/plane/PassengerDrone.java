package flight.reservation.plane;

import java.util.HashMap;
import java.util.Map;

public class PassengerDrone extends BaseAircraft {

    private static final Map<String, AircraftConfig> MODEL_CONFIGS = new HashMap<>();

    static {
        MODEL_CONFIGS.put("HypaHype", new AircraftConfig(2, 0));
    }

    public PassengerDrone(String model) {
        super(model, MODEL_CONFIGS);
    }
}
