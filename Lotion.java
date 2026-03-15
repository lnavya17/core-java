class Lotion {
    String brand;
    String type;
    double volume;
    double price;
    String fragrance;
    boolean isHypoallergenic;
    double spfValue;
    String skinType;
    boolean organic;
    String mainIngredient;
    int expiryMonths;
    String manufacturer;
    double oilContent;
    boolean isNonGreasy;
    String packaging;
    int stockCount;
    double hydrationRating;
    boolean parabenFree;
    String absorptionSpeed;
    boolean isDermatologistTested;

    Lotion(String brand, String type, double volume, double price, String fragrance, boolean isHypoallergenic, double spfValue, String skinType, boolean organic, String mainIngredient, int expiryMonths, String manufacturer, double oilContent, boolean isNonGreasy, String packaging, int stockCount, double hydrationRating, boolean parabenFree, String absorptionSpeed, boolean isDermatologistTested) {
        this.brand = brand;
        this.type = type;
        this.volume = volume;
        this.price = price;
        this.fragrance = fragrance;
        this.isHypoallergenic = isHypoallergenic;
        this.spfValue = spfValue;
        this.skinType = skinType;
        this.organic = organic;
        this.mainIngredient = mainIngredient;
        this.expiryMonths = expiryMonths;
        this.manufacturer = manufacturer;
        this.oilContent = oilContent;
        this.isNonGreasy = isNonGreasy;
        this.packaging = packaging;
        this.stockCount = stockCount;
        this.hydrationRating = hydrationRating;
        this.parabenFree = parabenFree;
        this.absorptionSpeed = absorptionSpeed;
        this.isDermatologistTested = isDermatologistTested;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Type: " + type);
        System.out.println("Volume: " + volume);
        System.out.println("Price: " + price);
        System.out.println("Fragrance: " + fragrance);
        System.out.println("Is Hypoallergenic: " + isHypoallergenic);
        System.out.println("Spf Value: " + spfValue);
        System.out.println("Skin Type: " + skinType);
        System.out.println("Organic: " + organic);
        System.out.println("Main Ingredient: " + mainIngredient);
        System.out.println("Expiry Months: " + expiryMonths);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Oil Content: " + oilContent);
        System.out.println("Is Non Greasy: " + isNonGreasy);
        System.out.println("Packaging: " + packaging);
        System.out.println("Stock Count: " + stockCount);
        System.out.println("Hydration Rating: " + hydrationRating);
        System.out.println("Paraben Free: " + parabenFree);
        System.out.println("Absorption Speed: " + absorptionSpeed);
        System.out.println("Is Dermatologist Tested: " + isDermatologistTested);
		System.out.println("------------------------------");
    }
}