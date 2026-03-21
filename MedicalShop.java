class MedicalShop {
    String name;
    String license;
    String location;
    String pharmacist;
    String gst;
    String contact;
    String open;
    String close;
    String stock;
    String owner;
    int staff;
    int inventory;
    int bikes;
    int racks;
    int customers;
    int age;
    int fridge;
    int lights;
    int fans;
    int computers;

    public MedicalShop(String name) {
        this(name, "L77", "Suburbs", "Dr. Lee", "GST001", "101", "10AM", "11PM", "Med", "Sam", 3, 500, 1, 10, 40, 5, 1, 6, 3, 1);
    }

    public MedicalShop(String name, String license, String location, String pharmacist, String gst, String contact, String open, String close, String stock, String owner, int staff, int inventory, int bikes, int racks, int customers, int age, int fridge, int lights, int fans, int computers) {
        this.name = name;
        this.license = license;
        this.location = location;
        this.pharmacist = pharmacist;
        this.gst = gst;
        this.contact = contact;
        this.open = open;
        this.close = close;
        this.stock = stock;
        this.owner = owner;
        this.staff = staff;
        this.inventory = inventory;
        this.bikes = bikes;
        this.racks = racks;
        this.customers = customers;
        this.age = age;
        this.fridge = fridge;
        this.lights = lights;
        this.fans = fans;
        this.computers = computers;
    }

    public void display() {
        System.out.println("Shop Name: " + name);
        System.out.println("License No: " + license);
        System.out.println("Location: " + location);
        System.out.println("Pharmacist: " + pharmacist);
        System.out.println("GST Number: " + gst);
        System.out.println("Contact: " + contact);
        System.out.println("Opening Time: " + open);
        System.out.println("Closing Time: " + close);
        System.out.println("Stock Type: " + stock);
        System.out.println("Owner: " + owner);
        System.out.println("Staff Count: " + staff);
        System.out.println("Inventory Level: " + inventory);
        System.out.println("Delivery Bikes: " + bikes);
        System.out.println("Racks: " + racks);
        System.out.println("Daily Customers: " + customers);
        System.out.println("Years in Business: " + age);
        System.out.println("Refrigerators: " + fridge);
        System.out.println("Lights: " + lights);
        System.out.println("Fans: " + fans);
        System.out.println("Computers: " + computers);
    }
}