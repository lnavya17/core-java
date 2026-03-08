class AirPurifier {
    int productId;
    String brand;
    String model;
    int coverageAreaSqFt;
    int cadrRating;
    String filterType;
    int filterLayersCount;
    boolean hasHeppaFilter;
    boolean hasCarbonFilter;
    int noiseLevelDb;
    int powerConsumptionWatts;
    boolean hasAirQualitySensor;
    String displayType;
    int fanSpeeds;
    boolean hasTimer;
    double price;
    double weightKg;
    String color;
    boolean isWifiEnabled;
    double userRating;

    AirPurifier() {
        System.out.println("AirPurifier constructor invoked");
    }
}