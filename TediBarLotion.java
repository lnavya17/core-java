class TediBarLotion {
    String name;
	String skinType;
	String phLevel;
	String scent;
	String ageGroup;
	String moistureLevel;
	String bottleType;
	String capColor;
	String ingredients;
	String allergenInfo;
    double volume;
	double cost;
	double tax;
	double phValue;
	double waterContent;
	double oilContent;
	double density;
	double height;
	double baseRadius;
	double pumpLength;

    public TediBarLotion(String skinType) {
        this(skinType, 300.0);
    }
    public TediBarLotion(String skinType, double cost) {
        this("TediBar", skinType, "Balanced", "Mild", "Infant", "High", "Pump", "Pink", "Aqua", "None", 200.0, cost, 18.0, 5.5, 70.0, 10.0, 1.0, 15.0, 4.0, 5.0);
    }
    public TediBarLotion(String name, String skinType, String phLevel, String scent, String ageGroup, String moistureLevel, String bottleType, String capColor, String ingredients, String allergenInfo, double volume, double cost, double tax, double phValue, double waterContent, double oilContent, double density, double height, double baseRadius, double pumpLength) {
        this.name = name; 
		this.skinType = skinType; 
		this.phLevel = phLevel; 
		this.scent = scent; 
		this.ageGroup = ageGroup; 
		this.moistureLevel = moistureLevel; 
		this.bottleType = bottleType; 
		this.capColor = capColor; 
		this.ingredients = ingredients; 
		this.allergenInfo = allergenInfo; 
		this.volume = volume; 
		this.cost = cost; 
		this.tax = tax; 
		this.phValue = phValue; 
		this.waterContent = waterContent; 
		this.oilContent = oilContent; 
		this.density = density; 
		this.height = height; 
		this.baseRadius = baseRadius; 
		this.pumpLength = pumpLength;
    }
    public void display() {
		System.out.println("Name: " + name);
		System.out.println("Skin Type: " + skinType);
		System.out.println("pH Level: " + phLevel);
		System.out.println("Scent: " + scent);
		System.out.println("Age Group: " + ageGroup);
		System.out.println("Moisture Level: " + moistureLevel);
		System.out.println("Bottle Type: " + bottleType);
		System.out.println("Cap Color: " + capColor);
		System.out.println("Ingredients: " + ingredients);
		System.out.println("Allergen Info: " + allergenInfo);
		System.out.println("Volume: " + volume);
		System.out.println("Cost: " + cost);
		System.out.println("Tax: " + tax);
		System.out.println("pH Value: " + phValue);
		System.out.println("Water Content: " + waterContent);
		System.out.println("Oil Content: " + oilContent);
		System.out.println("Density: " + density);
		System.out.println("Height: " + height);
		System.out.println("Base Radius: " + baseRadius);
		System.out.println("Pump Length: " + pumpLength);
	}
}