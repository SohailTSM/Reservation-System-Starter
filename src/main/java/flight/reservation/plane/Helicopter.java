package flight.reservation.plane;

import java.util.HashMap;
import java.util.Map;

public class Helicopter extends BaseAircraft {

    private static final Map<String, AircraftConfig> MODEL_CONFIGS = new HashMap<>();

    static {
        MODEL_CONFIGS.put("H1", new AircraftConfig(4, 2));
        MODEL_CONFIGS.put("H2", new AircraftConfig(6, 2));
    }

    public Helicopter(String model) {
        super(model, MODEL_CONFIGS);
    }
}
