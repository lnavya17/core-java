class LionDates {
    String variety;
    String origin;
    String packType;
    String grade;
    String expiry;
    String nutrition;
    String brand;
    String iron;
    String processing;
    String storage;
    double weight;
    double price;
    double sugar;
    double moisture;
    double fat;
    double protein;
    double fiber;
    double calories;
    double sodium;
    double magnesium;

    public LionDates(String origin) { 
        this(origin, 500.0); 
    }

    public LionDates(String origin, double weight) {
        this("Kimia", origin, "Tin", "Select", "2026", "High", "Lion", "Extreme", "Natural", "Room Temp", weight, 450.0, 65.0, 12.0, 0.4, 2.5, 8.0, 300.0, 2.0, 15.0);
    }

    public LionDates(String variety, String origin, String packType, String grade, String expiry, String nutrition, String brand, String iron, String processing, String storage, double weight, double price, double sugar, double moisture, double fat, double protein, double fiber, double calories, double sodium, double magnesium) {
        this.variety = variety;
        this.origin = origin;
        this.packType = packType;
        this.grade = grade;
        this.expiry = expiry;
        this.nutrition = nutrition;
        this.brand = brand;
        this.iron = iron;
        this.processing = processing;
        this.storage = storage;
        this.weight = weight;
        this.price = price;
        this.sugar = sugar;
        this.moisture = moisture;
        this.fat = fat;
        this.protein = protein;
        this.fiber = fiber;
        this.calories = calories;
        this.sodium = sodium;
        this.magnesium = magnesium;
    }

    public void display() {
        System.out.println("Variety: " + variety);
        System.out.println("Origin: " + origin);
        System.out.println("Pack Type: " + packType);
        System.out.println("Grade: " + grade);
        System.out.println("Expiry: " + expiry);
        System.out.println("Nutrition Level: " + nutrition);
        System.out.println("Brand: " + brand);
        System.out.println("Iron Content: " + iron);
        System.out.println("Processing: " + processing);
        System.out.println("Storage: " + storage);
        System.out.println("Weight: " + weight);
        System.out.println("Price: " + price);
        System.out.println("Sugar: " + sugar);
        System.out.println("Moisture: " + moisture);
        System.out.println("Fat: " + fat);
        System.out.println("Protein: " + protein);
        System.out.println("Fiber: " + fiber);
        System.out.println("Calories: " + calories);
        System.out.println("Sodium: " + sodium);
        System.out.println("Magnesium: " + magnesium);
    }
}