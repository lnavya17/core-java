class Drone {
    int droneId;
    String brand;
    String model;
    int flightTimeMinutes;
    int maxRangeMeters;
    double maxSpeedKph;
    String cameraResolution;
    int gimbalAxes;
    boolean hasObstacleAvoidance;
    double weightGrams;
    boolean requiresRegistration;
    int batteryCapacityMah;
    String transmissionSystem;
    boolean hasGps;
    double price;
    int internalStorageGb;
    String foldingMechanism;
    int maxWindSpeedResistanceKph;
    boolean hasReturnToHome;
    double userRating;

    Drone() {
        System.out.println("Drone constructor invoked");
    }
}