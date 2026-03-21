class PlasticPlate {
    String material;
    String color;
    String shape;
    String brand;
    String pattern;
    String finish;
    String grade;
    String durability;
    String heat;
    String category;
    int count;
    int diameter;
    int weight;
    int price;
    int rating;
    int depth;
    int thickness;
    int flex;
    int capacity;
    int box;

    public PlasticPlate(int count) {
        this("Polymer", "Clear", "Square", "Chef", "Ribbed", "Satin", "B", "Mid", "70C", "Snack", count, 8, 15, 200, 4, 1, 1, 2, 300, 50);
    }

    public PlasticPlate(String material, String color, String shape, String brand, String pattern, String finish, String grade, String durability, String heat, String category, int count, int diameter, int weight, int price, int rating, int depth, int thickness, int flex, int capacity, int box) {
        this.material = material;
        this.color = color;
        this.shape = shape;
        this.brand = brand;
        this.pattern = pattern;
        this.finish = finish;
        this.grade = grade;
        this.durability = durability;
        this.heat = heat;
        this.category = category;
        this.count = count;
        this.diameter = diameter;
        this.weight = weight;
        this.price = price;
        this.rating = rating;
        this.depth = depth;
        this.thickness = thickness;
        this.flex = flex;
        this.capacity = capacity;
        this.box = box;
    }

    public void display() {
        System.out.println("Material: " + material);
        System.out.println("Color: " + color);
        System.out.println("Shape: " + shape);
        System.out.println("Brand: " + brand);
        System.out.println("Pattern: " + pattern);
        System.out.println("Finish: " + finish);
        System.out.println("Grade: " + grade);
        System.out.println("Durability: " + durability);
        System.out.println("Heat Resistance: " + heat);
        System.out.println("Category: " + category);
        System.out.println("Count: " + count);
        System.out.println("Diameter: " + diameter);
        System.out.println("Weight: " + weight);
        System.out.println("Price: " + price);
        System.out.println("Rating: " + rating);
        System.out.println("Depth: " + depth);
        System.out.println("Thickness: " + thickness);
        System.out.println("Flexibility: " + flex);
        System.out.println("Capacity: " + capacity);
        System.out.println("Box Quantity: " + box);
    }
}