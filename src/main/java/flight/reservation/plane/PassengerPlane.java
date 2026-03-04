package flight.reservation.plane;

import java.util.HashMap;
import java.util.Map;

public class PassengerPlane extends BaseAircraft {

    private static final Map<String, AircraftConfig> MODEL_CONFIGS = new HashMap<>();

    static {
        MODEL_CONFIGS.put("A380", new AircraftConfig(500, 42));
        MODEL_CONFIGS.put("A350", new AircraftConfig(320, 40));
        MODEL_CONFIGS.put("Embraer 190", new AircraftConfig(25, 5));
        MODEL_CONFIGS.put("Antonov AN2", new AircraftConfig(15, 3));
    }

    public PassengerPlane(String model) {
        super(model, MODEL_CONFIGS);
    }
}
