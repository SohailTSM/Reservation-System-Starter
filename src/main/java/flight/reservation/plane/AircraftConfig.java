package flight.reservation.plane;

/**
 * Configuration data class for aircraft models
 * Holds passenger and crew capacity information
 */
class AircraftConfig {
    final int passengerCapacity;
    final int crewCapacity;

    AircraftConfig(int passengerCapacity, int crewCapacity) {
        this.passengerCapacity = passengerCapacity;
        this.crewCapacity = crewCapacity;
    }
}
