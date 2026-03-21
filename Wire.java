class Wire {
    String material;
    String color;
    String brand;
    String insulation;
    String type;
    String standard;
    String core;
    String jacket;
    String flexibility;
    String manufacturer;
    double length;
    double gauge;
    double resistance;
    double voltage;
    double current;
    double diameter;
    double weight;
    double price;
    double meltingPoint;
    double tension;
	
    public Wire(String material) { 
        this(material, 10.0); 
    }

    public Wire(String material, double length) { 
        this(material, length, "Red"); 
    }

    public Wire(String material, double length, String color) {
        this(material, color, "Havells", "PVC", "Single", "ISI", "Copper", "Rubber", "High", "Indo", 
             length, 12.0, 0.5, 240.0, 15.0, 2.0, 5.0, 500.0, 1085.0, 200.0);
    }
	
    public Wire(String material, String color, String brand, String insulation, String type, String standard, String core, String jacket, String flexibility, String manufacturer, double length, double gauge, double resistance, double voltage, double current, double diameter, double weight, double price, double meltingPoint, double tension) {
        this.material = material;
        this.color = color;
        this.brand = brand;
        this.insulation = insulation;
        this.type = type;
        this.standard = standard;
        this.core = core;
        this.jacket = jacket;
        this.flexibility = flexibility;
        this.manufacturer = manufacturer;
        this.length = length;
        this.gauge = gauge;
        this.resistance = resistance;
        this.voltage = voltage;
        this.current = current;
        this.diameter = diameter;
        this.weight = weight;
        this.price = price;
        this.meltingPoint = meltingPoint;
        this.tension = tension;
    }

    public void display() {
        System.out.println("Material: " + material);
        System.out.println("Color: " + color);
        System.out.println("Brand: " + brand);
        System.out.println("Insulation: " + insulation);
        System.out.println("Type: " + type);
        System.out.println("Standard: " + standard);
        System.out.println("Core: " + core);
        System.out.println("Jacket: " + jacket);
        System.out.println("Flexibility: " + flexibility);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Length: " + length);
        System.out.println("Gauge: " + gauge);
        System.out.println("Resistance: " + resistance);
        System.out.println("Voltage: " + voltage);
        System.out.println("Current: " + current);
        System.out.println("Diameter: " + diameter);
        System.out.println("Weight: " + weight);
        System.out.println("Price: " + price);
        System.out.println("Melting Point: " + meltingPoint);
        System.out.println("Tension: " + tension);
    }
}