class SolarPanel {
    int panelId;
    String brand;
    String model;
    int powerOutputWatts;
    double efficiencyPercentage;
    String cellType;
    int cellCount;
    double openCircuitVoltageV;
    double shortCircuitCurrentA;
    double weightKg;
    double lengthMm;
    double widthMm;
    double thicknessMm;
    String frameMaterial;
    int warrantyYears;
    double price;
    String connectorType;
    double operatingTemperatureRange;
    boolean isWeatherproof;
    double userRating;

    SolarPanel() {
        System.out.println("SolarPanel constructor invoked");
    }
}