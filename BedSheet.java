class BedSheet {
    String fabric;
    String size;
    String pattern;
    String color;
    String brand;
    String weave;
    String country;
    String washCare;
    String finish;
    String packaging;
    int threadCount;
    int gsm;
    int warranty;
    int items;
    int stock;
    int delivery;
    int width;
    int length;
    int rating;
    int layers;

    public BedSheet(String brand) {
        this("Linen", "Queen", "Striped", "Blue", brand, "Twill", "Turkey", "Machine Wash", "Crisp", "Bag", 600, 150, 24, 4, 100, 5, 220, 260, 5, 1);
    }

    public BedSheet(String fabric, String size, String pattern, String color, String brand, String weave, String country, String washCare, String finish, String packaging, int threadCount, int gsm, int warranty, int items, int stock, int delivery, int width, int length, int rating, int layers) {
        this.fabric = fabric;
        this.size = size;
        this.pattern = pattern;
        this.color = color;
        this.brand = brand;
        this.weave = weave;
        this.country = country;
        this.washCare = washCare;
        this.finish = finish;
        this.packaging = packaging;
        this.threadCount = threadCount;
        this.gsm = gsm;
        this.warranty = warranty;
        this.items = items;
        this.stock = stock;
        this.delivery = delivery;
        this.width = width;
        this.length = length;
        this.rating = rating;
        this.layers = layers;
    }

    public void display() {
        System.out.println("Fabric: " + fabric);
        System.out.println("Size: " + size);
        System.out.println("Pattern: " + pattern);
        System.out.println("Color: " + color);
        System.out.println("Brand: " + brand);
        System.out.println("Weave: " + weave);
        System.out.println("Country of Origin: " + country);
        System.out.println("Wash Care: " + washCare);
        System.out.println("Finish: " + finish);
        System.out.println("Packaging: " + packaging);
        System.out.println("Thread Count: " + threadCount);
        System.out.println("GSM: " + gsm);
        System.out.println("Warranty (Months): " + warranty);
        System.out.println("Items in Set: " + items);
        System.out.println("Stock Available: " + stock);
        System.out.println("Delivery (Days): " + delivery);
        System.out.println("Width: " + width + " cm");
        System.out.println("Length: " + length + " cm");
        System.out.println("Rating: " + rating + " / 5");
        System.out.println("Layers: " + layers);
    }
}