class Cylinder {
    double radius;
    double height;
    double volume;
    double area;
    double pressure;
    double density;
    double mass;
    double temp;
    double wallThickness;
    double flowRate;
    String gasType;
    String material;
    String color;
    String serialNo;
    String manufacturer;
    String valveType;
    String certification;
    String grade;
    String location;
    String status;

    public Cylinder(double radius, double height) {
        this(radius, height, 3.14 * radius * radius * height, 15.0, 200.0, 1.2, 40.0, 25.0, 4.0, 5.0, "Nitrogen", "Alloy", "Grey", "CY-001", "GasCorp", "Gate", "ISO", "B", "Yard", "Ready");
    }

    public Cylinder(double radius, double height, double volume, double area, double pressure, double density, double mass, double temp, double wallThickness, double flowRate, String gasType, String material, String color, String serialNo, String manufacturer, String valveType, String certification, String grade, String location, String status) {
        this.radius = radius;
        this.height = height;
        this.volume = volume;
        this.area = area;
        this.pressure = pressure;
        this.density = density;
        this.mass = mass;
        this.temp = temp;
        this.wallThickness = wallThickness;
        this.flowRate = flowRate;
        this.gasType = gasType;
        this.material = material;
        this.color = color;
        this.serialNo = serialNo;
        this.manufacturer = manufacturer;
        this.valveType = valveType;
        this.certification = certification;
        this.grade = grade;
        this.location = location;
        this.status = status;
    }

    public void display() {
        System.out.println("Radius: " + radius);
        System.out.println("Height: " + height);
        System.out.println("Volume: " + volume);
        System.out.println("Area: " + area);
        System.out.println("Pressure: " + pressure);
        System.out.println("Density: " + density);
        System.out.println("Mass: " + mass);
        System.out.println("Temperature: " + temp);
        System.out.println("Wall Thickness: " + wallThickness);
        System.out.println("Flow Rate: " + flowRate);
        System.out.println("Gas Type: " + gasType);
        System.out.println("Material: " + material);
        System.out.println("Color: " + color);
        System.out.println("Serial No: " + serialNo);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Valve Type: " + valveType);
        System.out.println("Certification: " + certification);
        System.out.println("Grade: " + grade);
        System.out.println("Location: " + location);
        System.out.println("Status: " + status);
    }
}