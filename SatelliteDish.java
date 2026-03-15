class SatelliteDish {
    int unitId;
    String band;
    double diameter;
    int gain;
    String focus;
    double noise;
    String location;
    int motors;
    double frequency;
    int power;
    String technician;
    boolean isTracking;

    SatelliteDish(int unitId) {
        this.unitId = unitId;
        System.out.println("ID: " + unitId);
    }

    SatelliteDish(String band) {
        this.band = band;
        System.out.println("Band: " + band);
    }

    SatelliteDish(double diameter) {
        this.diameter = diameter;
        System.out.println("Diam: " + diameter);
    }

    SatelliteDish(int gain, String focus) {
        this.gain = gain;
        this.focus = focus;
        System.out.println("Gain: " + gain + " | Focus: " + focus);
    }

    SatelliteDish(double noise, String location, int motors) {
        this.noise = noise;
        this.location = location;
        this.motors = motors;
        System.out.println("Noise: " + noise + " | Loc: " + location + " | Motors: " + motors);
    }

    SatelliteDish(double frequency, int power) {
        this.frequency = frequency;
        this.power = power;
        System.out.println("Freq: " + frequency + " | Power: " + power);
    }

    SatelliteDish(String technician, boolean isTracking) {
        this.technician = technician;
        this.isTracking = isTracking;
        System.out.println("Tech: " + technician + " | Tracking: " + isTracking);
    }
}