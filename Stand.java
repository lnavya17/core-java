class Stand {
    String material;
    double maxHeight;
    double minHeight;
    double weightCapacity;
    int legCount;
    boolean isFoldable;
    String color;
    double price;
    String brand;
    boolean isHeightAdjustable;
    String baseType;
    double footDiameter;
    boolean hasWheels;
    String lockMechanism;
    double weight;
    String warrantyPeriod;
    boolean isAntiSlip;
    int jointCount;
    String countryOfOrigin;
    boolean isPortable;

    Stand(String material, double maxHeight, double minHeight, double weightCapacity, int legCount, boolean isFoldable, String color, double price, String brand, boolean isHeightAdjustable, String baseType, double footDiameter, boolean hasWheels, String lockMechanism, double weight, String warrantyPeriod, boolean isAntiSlip, int jointCount, String countryOfOrigin, boolean isPortable) {
        this.material = material;
        this.maxHeight = maxHeight;
        this.minHeight = minHeight;
        this.weightCapacity = weightCapacity;
        this.legCount = legCount;
        this.isFoldable = isFoldable;
        this.color = color;
        this.price = price;
        this.brand = brand;
        this.isHeightAdjustable = isHeightAdjustable;
        this.baseType = baseType;
        this.footDiameter = footDiameter;
        this.hasWheels = hasWheels;
        this.lockMechanism = lockMechanism;
        this.weight = weight;
        this.warrantyPeriod = warrantyPeriod;
        this.isAntiSlip = isAntiSlip;
        this.jointCount = jointCount;
        this.countryOfOrigin = countryOfOrigin;
        this.isPortable = isPortable;
    }

    void display() {
        System.out.println("Material: " + material);
        System.out.println("Max Height: " + maxHeight);
        System.out.println("Min Height: " + minHeight);
        System.out.println("Weight Capacity: " + weightCapacity);
        System.out.println("Leg Count: " + legCount);
        System.out.println("Is Foldable: " + isFoldable);
        System.out.println("Color: " + color);
        System.out.println("Price: " + price);
        System.out.println("Brand: " + brand);
        System.out.println("Is Height Adjustable: " + isHeightAdjustable);
        System.out.println("Base Type: " + baseType);
        System.out.println("Foot Diameter: " + footDiameter);
        System.out.println("Has Wheels: " + hasWheels);
        System.out.println("Lock Mechanism: " + lockMechanism);
        System.out.println("Weight: " + weight);
        System.out.println("Warranty Period: " + warrantyPeriod);
        System.out.println("Is Anti Slip: " + isAntiSlip);
        System.out.println("Joint Count: " + jointCount);
        System.out.println("Country Of Origin: " + countryOfOrigin);
        System.out.println("Is Portable: " + isPortable);
		System.out.println("-----------------------");
    }
}