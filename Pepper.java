class Pepper {
    String variety;
    String color;
    int scovilleUnits;
    double weightGrams;
    boolean isOrganic;
    String origin;
    int seedCount;
    double shelfLifeDays;
    String tasteNote;
    boolean isDried;
    String brand;
    int batchNumber;
    double vitaminC;
    String farmLocation;
    boolean isSpicy;
    int harvestYear;
    String packaging;
    double marketPrice;
    String botanicalName;
    boolean exportQuality;

    Pepper(String variety, String color, int scovilleUnits, double weightGrams, boolean isOrganic, String origin,int seedCount, double shelfLifeDays, String tasteNote, boolean isDried, String brand, int batchNumber,double vitaminC, String farmLocation, boolean isSpicy, int harvestYear, String packaging,double marketPrice, String botanicalName, boolean exportQuality) {
        this.variety = variety;
        this.color = color;
        this.scovilleUnits = scovilleUnits;
        this.weightGrams = weightGrams;
        this.isOrganic = isOrganic;
        this.origin = origin;
        this.seedCount = seedCount;
        this.shelfLifeDays = shelfLifeDays;
        this.tasteNote = tasteNote;
        this.isDried = isDried;
        this.brand = brand;
        this.batchNumber = batchNumber;
        this.vitaminC = vitaminC;
        this.farmLocation = farmLocation;
        this.isSpicy = isSpicy;
        this.harvestYear = harvestYear;
        this.packaging = packaging;
        this.marketPrice = marketPrice;
        this.botanicalName = botanicalName;
        this.exportQuality = exportQuality;
    }

    void display() {
        System.out.println("Variety: " + variety);
        System.out.println("Color: " + color);
        System.out.println("Scoville Units: " + scovilleUnits);
        System.out.println("Weight: " + weightGrams);
        System.out.println("Organic: " + isOrganic);
        System.out.println("Origin: " + origin);
        System.out.println("Seeds: " + seedCount);
        System.out.println("Shelf Life: " + shelfLifeDays);
        System.out.println("Taste: " + tasteNote);
        System.out.println("Dried: " + isDried);
        System.out.println("Brand: " + brand);
        System.out.println("Batch No: " + batchNumber);
        System.out.println("Vitamin C: " + vitaminC);
        System.out.println("Farm: " + farmLocation);
        System.out.println("Spicy: " + isSpicy);
        System.out.println("Harvest Year: " + harvestYear);
        System.out.println("Packaging: " + packaging);
        System.out.println("Price: " + marketPrice);
        System.out.println("Botanical Name: " + botanicalName);
        System.out.println("Export Quality: " + exportQuality);
		System.out.println("-------------------------------");
    }
}