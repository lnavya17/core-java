class DumbBell {
    double weightKg;
    String material;
    String gripType;
    String brand;
    boolean isAdjustable;
    String shape;
    double handleDiameter;
    double price;
    String color;
    boolean isRubberCoated;
    int screwCount;
    double length;
    String manufacturer;
    boolean rustResistant;
    int warrantyMonths;
    String finish;
    boolean soldAsPair;
    double packageWeight;
    String exerciseTarget;
    boolean isEliteGrade;

    DumbBell(double weightKg, String material, String gripType, String brand, boolean isAdjustable, String shape, double handleDiameter, double price, String color, boolean isRubberCoated, int screwCount, double length, String manufacturer, boolean rustResistant, int warrantyMonths, String finish, boolean soldAsPair, double packageWeight, String exerciseTarget, boolean isEliteGrade) {
        this.weightKg = weightKg;
        this.material = material;
        this.gripType = gripType;
        this.brand = brand;
        this.isAdjustable = isAdjustable;
        this.shape = shape;
        this.handleDiameter = handleDiameter;
        this.price = price;
        this.color = color;
        this.isRubberCoated = isRubberCoated;
        this.screwCount = screwCount;
        this.length = length;
        this.manufacturer = manufacturer;
        this.rustResistant = rustResistant;
        this.warrantyMonths = warrantyMonths;
        this.finish = finish;
        this.soldAsPair = soldAsPair;
        this.packageWeight = packageWeight;
        this.exerciseTarget = exerciseTarget;
        this.isEliteGrade = isEliteGrade;
    }

    void display() {
        System.out.println("Weight Kg: " + weightKg);
        System.out.println("Material: " + material);
        System.out.println("Grip Type: " + gripType);
        System.out.println("Brand: " + brand);
        System.out.println("Is Adjustable: " + isAdjustable);
        System.out.println("Shape: " + shape);
        System.out.println("Handle Diameter: " + handleDiameter);
        System.out.println("Price: " + price);
        System.out.println("Color: " + color);
        System.out.println("Is Rubber Coated: " + isRubberCoated);
        System.out.println("Screw Count: " + screwCount);
        System.out.println("Length: " + length);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Rust Resistant: " + rustResistant);
        System.out.println("Warranty Months: " + warrantyMonths);
        System.out.println("Finish: " + finish);
        System.out.println("Sold As Pair: " + soldAsPair);
        System.out.println("Package Weight: " + packageWeight);
        System.out.println("Exercise Target: " + exerciseTarget);
        System.out.println("Is Elite Grade: " + isEliteGrade);
		System.out.println("-------------------------------");
    }
}