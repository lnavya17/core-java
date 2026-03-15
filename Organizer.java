class Organizer {
    String material;
    int compartmentCount;
    double length;
    double width;
    double height;
    String color;
    boolean isStackable;
    double price;
    String brand;
    boolean hasLid;
    int pocketCount;
    String useCase;
    double weight;
    boolean isTransparent;
    String manufacturer;
    int yearProduced;
    boolean isEcoFriendly;
    String lockType;
    boolean hasHandles;
    int maximumLoad;

    Organizer(String material, int compartmentCount, double length, double width, double height, String color, boolean isStackable, double price, String brand, boolean hasLid, int pocketCount, String useCase, double weight, boolean isTransparent, String manufacturer, int yearProduced, boolean isEcoFriendly, String lockType, boolean hasHandles, int maximumLoad) {
        this.material = material;
        this.compartmentCount = compartmentCount;
        this.length = length;
        this.width = width;
        this.height = height;
        this.color = color;
        this.isStackable = isStackable;
        this.price = price;
        this.brand = brand;
        this.hasLid = hasLid;
        this.pocketCount = pocketCount;
        this.useCase = useCase;
        this.weight = weight;
        this.isTransparent = isTransparent;
        this.manufacturer = manufacturer;
        this.yearProduced = yearProduced;
        this.isEcoFriendly = isEcoFriendly;
        this.lockType = lockType;
        this.hasHandles = hasHandles;
        this.maximumLoad = maximumLoad;
    }

    void display() {
        System.out.println("Material: " + material);
        System.out.println("Compartment Count: " + compartmentCount);
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Height: " + height);
        System.out.println("Color: " + color);
        System.out.println("Is Stackable: " + isStackable);
        System.out.println("Price: " + price);
        System.out.println("Brand: " + brand);
        System.out.println("Has Lid: " + hasLid);
        System.out.println("Pocket Count: " + pocketCount);
        System.out.println("Use Case: " + useCase);
        System.out.println("Weight: " + weight);
        System.out.println("Is Transparent: " + isTransparent);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Year Produced: " + yearProduced);
        System.out.println("Is Eco Friendly: " + isEcoFriendly);
        System.out.println("Lock Type: " + lockType);
        System.out.println("Has Handles: " + hasHandles);
        System.out.println("Maximum Load: " + maximumLoad);
		System.out.println("---------------------------------");
    }
}