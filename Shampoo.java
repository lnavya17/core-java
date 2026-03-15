class Shampoo {
    String brand;
    String scent;
    double volumeMl;
    double price;
    String hairType;
    boolean isSulfateFree;
    double phLevel;
    String manufacturer;
    int expiryMonths;
    String mainIngredient;
    boolean hasConditioner;
    boolean antiDandruff;
    String packagingMaterial;
    double density;
    int viscosity;
    boolean isOrganic;
    String color;
    double waterContent;
    boolean crueltyFree;
    int batchNumber;

    Shampoo(String brand, String scent, double volumeMl, double price, String hairType, boolean isSulfateFree, double phLevel, String manufacturer, int expiryMonths, String mainIngredient, boolean hasConditioner, boolean antiDandruff, String packagingMaterial, double density, int viscosity, boolean isOrganic, String color, double waterContent, boolean crueltyFree, int batchNumber) {
        this.brand = brand;
        this.scent = scent;
        this.volumeMl = volumeMl;
        this.price = price;
        this.hairType = hairType;
        this.isSulfateFree = isSulfateFree;
        this.phLevel = phLevel;
        this.manufacturer = manufacturer;
        this.expiryMonths = expiryMonths;
        this.mainIngredient = mainIngredient;
        this.hasConditioner = hasConditioner;
        this.antiDandruff = antiDandruff;
        this.packagingMaterial = packagingMaterial;
        this.density = density;
        this.viscosity = viscosity;
        this.isOrganic = isOrganic;
        this.color = color;
        this.waterContent = waterContent;
        this.crueltyFree = crueltyFree;
        this.batchNumber = batchNumber;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Scent: " + scent);
        System.out.println("Volume Ml: " + volumeMl);
        System.out.println("Price: " + price);
        System.out.println("Hair Type: " + hairType);
        System.out.println("Is Sulfate Free: " + isSulfateFree);
        System.out.println("Ph Level: " + phLevel);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Expiry Months: " + expiryMonths);
        System.out.println("Main Ingredient: " + mainIngredient);
        System.out.println("Has Conditioner: " + hasConditioner);
        System.out.println("Anti Dandruff: " + antiDandruff);
        System.out.println("Packaging Material: " + packagingMaterial);
        System.out.println("Density: " + density);
        System.out.println("Viscosity: " + viscosity);
        System.out.println("Is Organic: " + isOrganic);
        System.out.println("Color: " + color);
        System.out.println("Water Content: " + waterContent);
        System.out.println("Cruelty Free: " + crueltyFree);
        System.out.println("Batch Number: " + batchNumber);
		System.out.println("----------------------------");
    }
}