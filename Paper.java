class Paper {
    int gsm;
    String type;
    String finish;
    double width;
    double height;
    String color;
    boolean isRecycled;
    int opacity;
    double brightness;
    String manufacturer;
    int sheetCount;
    double price;
    boolean isAcidFree;
    String grainDirection;
    int shelfLifeYears;
    String coating;
    double thickness;
    int waterResistance;
    String brand;
    boolean isHandmade;

    Paper(int gsm, String type, String finish, double width, double height, String color, boolean isRecycled, int opacity, double brightness, String manufacturer, int sheetCount, double price, boolean isAcidFree, String grainDirection, int shelfLifeYears, String coating, double thickness, int waterResistance, String brand, boolean isHandmade) {
        this.gsm = gsm;
        this.type = type;
        this.finish = finish;
        this.width = width;
        this.height = height;
        this.color = color;
        this.isRecycled = isRecycled;
        this.opacity = opacity;
        this.brightness = brightness;
        this.manufacturer = manufacturer;
        this.sheetCount = sheetCount;
        this.price = price;
        this.isAcidFree = isAcidFree;
        this.grainDirection = grainDirection;
        this.shelfLifeYears = shelfLifeYears;
        this.coating = coating;
        this.thickness = thickness;
        this.waterResistance = waterResistance;
        this.brand = brand;
        this.isHandmade = isHandmade;
    }

    void display() {
        System.out.println("GSM: " + gsm);
        System.out.println("Type: " + type);
        System.out.println("Finish: " + finish);
        System.out.println("Width: " + width);
        System.out.println("Height: " + height);
        System.out.println("Color: " + color);
        System.out.println("Is Recycled: " + isRecycled);
        System.out.println("Opacity: " + opacity);
        System.out.println("Brightness: " + brightness);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Sheet Count: " + sheetCount);
        System.out.println("Price: " + price);
        System.out.println("Is Acid Free: " + isAcidFree);
        System.out.println("Grain Direction: " + grainDirection);
        System.out.println("Shelf Life Years: " + shelfLifeYears);
        System.out.println("Coating: " + coating);
        System.out.println("Thickness: " + thickness);
        System.out.println("Water Resistance: " + waterResistance);
        System.out.println("Brand: " + brand);
        System.out.println("Is Handmade: " + isHandmade);
		System.out.println("-----------------------------");
    }
}