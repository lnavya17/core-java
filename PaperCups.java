class PaperCups {
    String material;
    String capacity;
    String color;
    String coating;
    String brand;
    String pattern;
    String occasion;
    String rimType;
    String shape;
    String thickness;
    int count;
    int stackHeight;
    int weight;
    int price;
    int discount;
    int rating;
    int reorder;
    int temp;
    int layers;
    int box;

    public PaperCups(int count) { 
        this(count, "100ml"); 
    }

    public PaperCups(int count, String capacity) { 
        this(count, capacity, "White"); 
    }

    public PaperCups(int count, String capacity, String color) {
        this("Paper", capacity, color, "PLA", "GreenCup", "Leaf", "Wedding", "Flat", "Round", "Medium", count, 60, 8, 150, 10, 5, 20, 90, 1, 1000);
    }

    public PaperCups(String material, String capacity, String color, String coating, String brand, String pattern, String occasion, String rimType, String shape, String thickness, int count, int stackHeight, int weight, int price, int discount, int rating, int reorder, int temp, int layers, int box) {
        this.material = material;
        this.capacity = capacity;
        this.color = color;
        this.coating = coating;
        this.brand = brand;
        this.pattern = pattern;
        this.occasion = occasion;
        this.rimType = rimType;
        this.shape = shape;
        this.thickness = thickness;
        this.count = count;
        this.stackHeight = stackHeight;
        this.weight = weight;
        this.price = price;
        this.discount = discount;
        this.rating = rating;
        this.reorder = reorder;
        this.temp = temp;
        this.layers = layers;
        this.box = box;
    }

    public void display() {
        System.out.println("Material: " + material);
        System.out.println("Capacity: " + capacity);
        System.out.println("Color: " + color);
        System.out.println("Coating: " + coating);
        System.out.println("Brand: " + brand);
        System.out.println("Pattern: " + pattern);
        System.out.println("Occasion: " + occasion);
        System.out.println("Rim Type: " + rimType);
        System.out.println("Shape: " + shape);
        System.out.println("Thickness: " + thickness);
        System.out.println("Count: " + count);
        System.out.println("Stack Height: " + stackHeight);
        System.out.println("Weight: " + weight);
        System.out.println("Price: " + price);
        System.out.println("Discount: " + discount);
        System.out.println("Rating: " + rating);
        System.out.println("Reorder Point: " + reorder);
        System.out.println("Temperature Max: " + temp);
        System.out.println("Layers: " + layers);
        System.out.println("Box Quantity: " + box);
    }
}