class Conditioner {
    String brand;
    String targetHairType;
    double price;
    double volume;
    boolean leaveIn;
    String primaryOil;
    int applicationTimeMinutes;
    double phBalance;
    boolean colorSafe;
    String manufacturer;
    boolean uvProtection;
    int hydrationLevel;
    String scent;
    boolean isVegan;
    double siliconPercentage;
    String shelfLife;
    boolean parabenFree;
    double washEaseRating;
    String thickness;
    int stockCount;

    Conditioner(String brand, String targetHairType, double price, double volume, boolean leaveIn, String primaryOil, int applicationTimeMinutes, double phBalance, boolean colorSafe, String manufacturer, boolean uvProtection, int hydrationLevel, String scent, boolean isVegan, double siliconPercentage, String shelfLife, boolean parabenFree, double washEaseRating, String thickness, int stockCount) {
        this.brand = brand;
        this.targetHairType = targetHairType;
        this.price = price;
        this.volume = volume;
        this.leaveIn = leaveIn;
        this.primaryOil = primaryOil;
        this.applicationTimeMinutes = applicationTimeMinutes;
        this.phBalance = phBalance;
        this.colorSafe = colorSafe;
        this.manufacturer = manufacturer;
        this.uvProtection = uvProtection;
        this.hydrationLevel = hydrationLevel;
        this.scent = scent;
        this.isVegan = isVegan;
        this.siliconPercentage = siliconPercentage;
        this.shelfLife = shelfLife;
        this.parabenFree = parabenFree;
        this.washEaseRating = washEaseRating;
        this.thickness = thickness;
        this.stockCount = stockCount;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Target Hair Type: " + targetHairType);
        System.out.println("Price: " + price);
        System.out.println("Volume: " + volume);
        System.out.println("Leave In: " + leaveIn);
        System.out.println("Primary Oil: " + primaryOil);
        System.out.println("Application Time Minutes: " + applicationTimeMinutes);
        System.out.println("Ph Balance: " + phBalance);
        System.out.println("Color Safe: " + colorSafe);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Uv Protection: " + uvProtection);
        System.out.println("Hydration Level: " + hydrationLevel);
        System.out.println("Scent: " + scent);
        System.out.println("Is Vegan: " + isVegan);
        System.out.println("Silicon Percentage: " + siliconPercentage);
        System.out.println("Shelf Life: " + shelfLife);
        System.out.println("Paraben Free: " + parabenFree);
        System.out.println("Wash Ease Rating: " + washEaseRating);
        System.out.println("Thickness: " + thickness);
        System.out.println("Stock Count: " + stockCount);
		System.out.println("------------------------------");
    }
}