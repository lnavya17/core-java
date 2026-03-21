class ZanduBalm {
    String brand;
	String variant;
	String fragrance;
	String packaging;
	String targetPain;
	String manufacturer;
	String batchNo;
	String color;
	String texture;
	String sideEffects;
	double price;
	double weight;
	double menthol;
	double camphor;
	double discount;
	double rating;
	double thickness;
	double width;
	double length;
	double depth;
    public ZanduBalm(String variant) {
        this("Zandu", variant, "Strong", "Jar", "Headache", "Emami", "B123", "White", "Ointment", "None", 40.0, 10.0, 15.0, 10.0, 5.0, 4.5, 2.0, 3.0, 3.0, 3.0);
    }

    public ZanduBalm(String brand, String variant, String fragrance, String packaging, String targetPain, String manufacturer, String batchNo, String color, String texture, String sideEffects, double price, double weight, double menthol, double camphor, double discount, double rating, double thickness, double width, double length, double depth) {
        this.brand = brand; 
		this.variant = variant; 
		this.fragrance = fragrance; 
		this.packaging = packaging;
        this.targetPain = targetPain; 
		this.manufacturer = manufacturer; 
		this.batchNo = batchNo; 
		this.color = color;
        this.texture = texture; 
		this.sideEffects = sideEffects; 
		this.price = price; 
		this.weight = weight;
        this.menthol = menthol; 
		this.camphor = camphor; 
		this.discount = discount; 
		this.rating = rating;
        this.thickness = thickness; 
		this.width = width; 
		this.length = length; 
		this.depth = depth;
    }
    public void display(){
		System.out.println("Brand: " + brand);
		System.out.println("Variant: " + variant);
		System.out.println("Fragrance: " + fragrance);
		System.out.println("Packaging: " + packaging);
		System.out.println("Target Pain: " + targetPain);
		System.out.println("Manufacturer: " + manufacturer);
		System.out.println("Batch No: " + batchNo);
		System.out.println("Color: " + color);
		System.out.println("Texture: " + texture);
		System.out.println("Side Effects: " + sideEffects);
		System.out.println("Price: " + price);
		System.out.println("Weight: " + weight);
		System.out.println("Menthol: " + menthol);
		System.out.println("Camphor: " + camphor);
		System.out.println("Discount: " + discount);
		System.out.println("Rating: " + rating);
		System.out.println("Thickness: " + thickness);
		System.out.println("Width: " + width);
		System.out.println("Length: " + length);
		System.out.println("Depth: " + depth);
	}
}