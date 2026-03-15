class Garlic {
    String variety;
    int cloveCount;
    double weight;
    String origin;
    double pungencyLevel;
    boolean isOrganic;
    String harvestDate;
    double bulbDiameter;
    int shelfLifeDays;
    String flavorProfile;
    boolean isPeeled;
    double pricePerKg;
    String moistureContent;
    int vitaminC;
    double sulfurContent;
    String farmName;
    boolean isSmoked;
    int antioxidantLevel;
    String preservationMethod;
    boolean isGeneticallyModified;

    Garlic(String variety, int cloveCount, double weight, String origin, double pungencyLevel, boolean isOrganic, String harvestDate, double bulbDiameter, int shelfLifeDays, String flavorProfile, boolean isPeeled, double pricePerKg, String moistureContent, int vitaminC, double sulfurContent, String farmName, boolean isSmoked, int antioxidantLevel, String preservationMethod, boolean isGeneticallyModified) {
        this.variety = variety;
        this.cloveCount = cloveCount;
        this.weight = weight;
        this.origin = origin;
        this.pungencyLevel = pungencyLevel;
        this.isOrganic = isOrganic;
        this.harvestDate = harvestDate;
        this.bulbDiameter = bulbDiameter;
        this.shelfLifeDays = shelfLifeDays;
        this.flavorProfile = flavorProfile;
        this.isPeeled = isPeeled;
        this.pricePerKg = pricePerKg;
        this.moistureContent = moistureContent;
        this.vitaminC = vitaminC;
        this.sulfurContent = sulfurContent;
        this.farmName = farmName;
        this.isSmoked = isSmoked;
        this.antioxidantLevel = antioxidantLevel;
        this.preservationMethod = preservationMethod;
        this.isGeneticallyModified = isGeneticallyModified;
    }

    void display() {
        System.out.println("Variety: " + variety);
        System.out.println("Clove Count: " + cloveCount);
        System.out.println("Weight: " + weight);
        System.out.println("Origin: " + origin);
        System.out.println("Pungency Level: " + pungencyLevel);
        System.out.println("Is Organic: " + isOrganic);
        System.out.println("Harvest Date: " + harvestDate);
        System.out.println("Bulb Diameter: " + bulbDiameter);
        System.out.println("Shelf Life Days: " + shelfLifeDays);
        System.out.println("Flavor Profile: " + flavorProfile);
        System.out.println("Is Peeled: " + isPeeled);
        System.out.println("Price Per Kg: " + pricePerKg);
        System.out.println("Moisture Content: " + moistureContent);
        System.out.println("Vitamin C: " + vitaminC);
        System.out.println("Sulfur Content: " + sulfurContent);
        System.out.println("Farm Name: " + farmName);
        System.out.println("Is Smoked: " + isSmoked);
        System.out.println("Antioxidant Level: " + antioxidantLevel);
        System.out.println("Preservation Method: " + preservationMethod);
        System.out.println("Is Genetically Modified: " + isGeneticallyModified);
		System.out.println("-----------------------------");
    }
}