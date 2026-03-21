class SoapHolder {
    String material;
    String shape;
    String color;
    String mounting;
    String brand;
    String finish;
    String style;
    String suction;
    String drainage;
    String grip;
	double price;
    double weight;
    double length;
    double width;
    double height;
    double depth;
    double holeSize;
    double load;
    double thickness;
    double cost;

    public SoapHolder(String brand) {
        this("Plastic", "Oval", "White", "Wall", brand, "Glossy", "Modern", 
             "None", "Slotted", "Firm", 150.0, 50.0, 12.0, 8.0, 2.0, 1.0, 
             0.5, 1.0, 0.3, 80.0);
    }

    public SoapHolder(String material, String shape, String color, String mounting, String brand, String finish, String style, String suction, String drainage, String grip, double price, double weight, double length, double width, double height, double depth, double holeSize, double load, double thickness, double cost) {
        this.material = material;
        this.shape = shape;
        this.color = color;
        this.mounting = mounting;
        this.brand = brand;
        this.finish = finish;
        this.style = style;
        this.suction = suction;
        this.drainage = drainage;
        this.grip = grip;
        this.price = price;
        this.weight = weight;
        this.length = length;
        this.width = width;
        this.height = height;
        this.depth = depth;
        this.holeSize = holeSize;
        this.load = load;
        this.thickness = thickness;
        this.cost = cost;
    }

    public void display() {
        System.out.println("Material: " + material);
        System.out.println("Shape: " + shape);
        System.out.println("Color: " + color);
        System.out.println("Mounting: " + mounting);
        System.out.println("Brand: " + brand);
        System.out.println("Finish: " + finish);
        System.out.println("Style: " + style);
        System.out.println("Suction: " + suction);
        System.out.println("Drainage: " + drainage);
        System.out.println("Grip: " + grip);
        System.out.println("Price: " + price);
        System.out.println("Weight: " + weight);
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Height: " + height);
        System.out.println("Depth: " + depth);
        System.out.println("Hole Size: " + holeSize);
        System.out.println("Load Capacity: " + load);
        System.out.println("Thickness: " + thickness);
        System.out.println("Cost: " + cost);
    }
}