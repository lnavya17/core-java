class Comb {
    String material;
    String type;
    String color;
    String brand;
    String gripType;
    String teethSpacing;
    String flexibility;
    String finish;
    String durability;
    String size;
    int teethCount;
    int handleLength;
    int totalLength;
    int width;
    int thickness;
    int weight;
    int staticLevel;
    int heatResist;
    int age;
    int rating;
	
    public Comb(String type) { 
        this(type, 120); 
    }

    public Comb(String type, int teethCount) {
        this("Wood", type, "Brown", "Nature", "Soft", "Fine", "Low", "Polished", "High", "L", teethCount, 12, 22, 4, 1, 40, 0, 150, 30, 5);
    }

    public Comb(String material, String type, String color, String brand, String gripType, String teethSpacing, String flexibility, String finish, String durability, String size, int teethCount, int handleLength, int totalLength, int width, int thickness, int weight, int staticLevel, int heatResist, int age, int rating) {
        this.material = material;
        this.type = type;
        this.color = color;
        this.brand = brand;
        this.gripType = gripType;
        this.teethSpacing = teethSpacing;
        this.flexibility = flexibility;
        this.finish = finish;
        this.durability = durability;
        this.size = size;
        this.teethCount = teethCount;
        this.handleLength = handleLength;
        this.totalLength = totalLength;
        this.width = width;
        this.thickness = thickness;
        this.weight = weight;
        this.staticLevel = staticLevel;
        this.heatResist = heatResist;
        this.age = age;
        this.rating = rating;
    }

    public void display() {
        System.out.println("Material: " + material);
        System.out.println("Type: " + type);
        System.out.println("Color: " + color);
        System.out.println("Brand: " + brand);
        System.out.println("Grip Type: " + gripType);
        System.out.println("Teeth Spacing: " + teethSpacing);
        System.out.println("Flexibility: " + flexibility);
        System.out.println("Finish: " + finish);
        System.out.println("Durability: " + durability);
        System.out.println("Size: " + size);
        System.out.println("Teeth Count: " + teethCount);
        System.out.println("Handle Length: " + handleLength);
        System.out.println("Total Length: " + totalLength);
        System.out.println("Width: " + width);
        System.out.println("Thickness: " + thickness);
        System.out.println("Weight: " + weight);
        System.out.println("Static Level: " + staticLevel);
        System.out.println("Heat Resistance: " + heatResist);
        System.out.println("Age (Days/Months): " + age);
        System.out.println("Rating: " + rating);
    }
}