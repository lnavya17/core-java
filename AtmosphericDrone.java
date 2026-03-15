class AtmosphericDrone {
    int droneId;
    String wingType;
    double flightAlt;
    int battery;
    String payload;
    double windSpeed;
    String region;
    int rotors;
    double weight;
    int range;
    String pilot;
    boolean autopilot;

    AtmosphericDrone(int droneId) {
        this.droneId = droneId;
        System.out.println("ID: " + droneId);
    }

    AtmosphericDrone(String wingType) {
        this.wingType = wingType;
        System.out.println("Wings: " + wingType);
    }

    AtmosphericDrone(double flightAlt) {
        this.flightAlt = flightAlt;
        System.out.println("Alt: " + flightAlt);
    }

    AtmosphericDrone(int battery, String payload) {
        this.battery = battery;
        this.payload = payload;
        System.out.println("Battery: " + battery + " | Payload: " + payload);
    }

    AtmosphericDrone(double windSpeed, String region, int rotors) {
        this.windSpeed = windSpeed;
        this.region = region;
        this.rotors = rotors;
        System.out.println("Wind: " + windSpeed + " | Region: " + region + " | Rotors: " + rotors);
    }

    AtmosphericDrone(double weight, int range) {
        this.weight = weight;
        this.range = range;
        System.out.println("Weight: " + weight + " | Range: " + range);
    }

    AtmosphericDrone(String pilot, boolean autopilot) {
        this.pilot = pilot;
        this.autopilot = autopilot;
        System.out.println("Pilot: " + pilot + " | Autopilot: " + autopilot);
    }
}