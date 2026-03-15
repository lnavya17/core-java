class WallPaper {
    String material;
    String pattern;
    double width;
    double height;
    int rollCount;
    String colorHex;
    boolean isWaterproof;
    double pricePerRoll;
    String texture;
    int durabilityYears;
    String brand;
    boolean adhesiveIncluded;
    double thickness;
    String roomType;
    int patternRepeatCm;
    String originCountry;
    boolean ecoFriendly;
    int stockQuantity;
    String finishType;
    double weight;

    WallPaper(String material, String pattern, double width, double height, int rollCount, String colorHex,boolean isWaterproof, double pricePerRoll, String texture, int durabilityYears, String brand,boolean adhesiveIncluded, double thickness, String roomType, int patternRepeatCm, String originCountry,boolean ecoFriendly, int stockQuantity, String finishType, double weight) {
        this.material = material;
        this.pattern = pattern;
        this.width = width;
        this.height = height;
        this.rollCount = rollCount;
        this.colorHex = colorHex;
        this.isWaterproof = isWaterproof;
        this.pricePerRoll = pricePerRoll;
        this.texture = texture;
        this.durabilityYears = durabilityYears;
        this.brand = brand;
        this.adhesiveIncluded = adhesiveIncluded;
        this.thickness = thickness;
        this.roomType = roomType;
        this.patternRepeatCm = patternRepeatCm;
        this.originCountry = originCountry;
        this.ecoFriendly = ecoFriendly;
        this.stockQuantity = stockQuantity;
        this.finishType = finishType;
        this.weight = weight;
    }

    void display() {
        System.out.println("Material: " + material);
        System.out.println("Pattern: " + pattern);
        System.out.println("Width: " + width);
        System.out.println("Height: " + height);
        System.out.println("Roll Count: " + rollCount);
        System.out.println("Color Hex: " + colorHex);
        System.out.println("Waterproof: " + isWaterproof);
        System.out.println("Price per Roll: " + pricePerRoll);
        System.out.println("Texture: " + texture);
        System.out.println("Durability (Years): " + durabilityYears);
        System.out.println("Brand: " + brand);
        System.out.println("Adhesive Included: " + adhesiveIncluded);
        System.out.println("Thickness: " + thickness);
        System.out.println("Room Type: " + roomType);
        System.out.println("Pattern Repeat (cm): " + patternRepeatCm);
        System.out.println("Origin: " + originCountry);
        System.out.println("Eco Friendly: " + ecoFriendly);
        System.out.println("Stock: " + stockQuantity);
        System.out.println("Finish: " + finishType);
        System.out.println("Weight: " + weight);
		
		System.out.println("----------------------------");
    }
}