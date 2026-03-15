class Trophy {
    String title;
    String material;
    double weight;
    double height;
    int yearAwarded;
    String recipientName;
    String competition;
    boolean isGoldPlated;
    double value;
    String manufacturer;
    String baseMaterial;
    boolean hasEngraving;
    int handleCount;
    String color;
    boolean isPerpetual;
    double diameter;
    String storageLocation;
    boolean isFragile;
    int maintenanceFrequency;
    String historicalSignificance;

    Trophy(String title, String material, double weight, double height, int yearAwarded, String recipientName, String competition, boolean isGoldPlated, double value, String manufacturer, String baseMaterial, boolean hasEngraving, int handleCount, String color, boolean isPerpetual, double diameter, String storageLocation, boolean isFragile, int maintenanceFrequency, String historicalSignificance) {
        this.title = title;
        this.material = material;
        this.weight = weight;
        this.height = height;
        this.yearAwarded = yearAwarded;
        this.recipientName = recipientName;
        this.competition = competition;
        this.isGoldPlated = isGoldPlated;
        this.value = value;
        this.manufacturer = manufacturer;
        this.baseMaterial = baseMaterial;
        this.hasEngraving = hasEngraving;
        this.handleCount = handleCount;
        this.color = color;
        this.isPerpetual = isPerpetual;
        this.diameter = diameter;
        this.storageLocation = storageLocation;
        this.isFragile = isFragile;
        this.maintenanceFrequency = maintenanceFrequency;
        this.historicalSignificance = historicalSignificance;
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Material: " + material);
        System.out.println("Weight: " + weight);
        System.out.println("Height: " + height);
        System.out.println("Year Awarded: " + yearAwarded);
        System.out.println("Recipient Name: " + recipientName);
        System.out.println("Competition: " + competition);
        System.out.println("Is Gold Plated: " + isGoldPlated);
        System.out.println("Value: " + value);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Base Material: " + baseMaterial);
        System.out.println("Has Engraving: " + hasEngraving);
        System.out.println("Handle Count: " + handleCount);
        System.out.println("Color: " + color);
        System.out.println("Is Perpetual: " + isPerpetual);
        System.out.println("Diameter: " + diameter);
        System.out.println("Storage Location: " + storageLocation);
        System.out.println("Is Fragile: " + isFragile);
        System.out.println("Maintenance Frequency: " + maintenanceFrequency);
        System.out.println("Historical Significance: " + historicalSignificance);
		System.out.println("-------------------------");
    }
}