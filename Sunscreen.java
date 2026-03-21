class Sunscreen {
    String brand;
    String spf;
    String pa;
    String skinType;
    String waterResist;
    String texture;
    String scent;
    String packageType;
    String uvFilter;
    String tint;
    double price;
    double volume;
    double zinc;
    double alcohol;
    double rating;
    double discount;
    double ph;
    double shelfLife;
    double viscosity;
    double cost;

    public Sunscreen(String brand) { 
        this(brand, "SPF 50"); 
    }

    public Sunscreen(String brand, String spf) {
        this(brand, spf, "PA++++", "Dry", "No", "Gel", "Coconut", "Bottle","Chemical", "Peach", 800.0, 100.0, 10.0, 2.0, 4.5, 0.0,6.0, 36.0, 300.0, 600.0);
    }

    public Sunscreen(String brand, String spf, String pa, String skinType, String waterResist, String texture, String scent, String packageType, String uvFilter, String tint, double price, double volume, double zinc, double alcohol, double rating, double discount, double ph, double shelfLife, double viscosity, double cost) {
        this.brand = brand;
        this.spf = spf;
        this.pa = pa;
        this.skinType = skinType;
        this.waterResist = waterResist;
        this.texture = texture;
        this.scent = scent;
        this.packageType = packageType;
        this.uvFilter = uvFilter;
        this.tint = tint;
        this.price = price;
        this.volume = volume;
        this.zinc = zinc;
        this.alcohol = alcohol;
        this.rating = rating;
        this.discount = discount;
        this.ph = ph;
        this.shelfLife = shelfLife;
        this.viscosity = viscosity;
        this.cost = cost;
    }

    public void display() {
        System.out.println("Brand: " + brand);
        System.out.println("SPF: " + spf);
        System.out.println("PA: " + pa);
        System.out.println("Skin Type: " + skinType);
        System.out.println("Water Resistant: " + waterResist);
        System.out.println("Texture: " + texture);
        System.out.println("Scent: " + scent);
        System.out.println("Package Type: " + packageType);
        System.out.println("UV Filter: " + uvFilter);
        System.out.println("Tint: " + tint);
        System.out.println("Price: " + price);
        System.out.println("Volume: " + volume);
        System.out.println("Zinc Content: " + zinc);
        System.out.println("Alcohol Content: " + alcohol);
        System.out.println("Rating: " + rating);
        System.out.println("Discount: " + discount);
        System.out.println("pH Level: " + ph);
        System.out.println("Shelf Life (Months): " + shelfLife);
        System.out.println("Viscosity: " + viscosity);
        System.out.println("Cost: " + cost);
    }
}