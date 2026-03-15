public class StandExecutor {
    public static void main(String[] args) {

        Stand s1 = new Stand("Aluminum", 180.5, 60.0, 5.0, 3, true, "Black", 45.99, "Manfrotto", true, "Tripod", 50.0, false, "Flip Lock", 1.2, "2 Years", true, 3, "Italy", true);
        Stand s2 = new Stand("Steel", 150.0, 90.0, 10.0, 1, false, "Silver", 25.50, "On-Stage", true, "Round Base", 30.0, false, "Twist Clutch", 3.5, "1 Year", true, 1, "USA", false);
        Stand s3 = new Stand("Carbon Fiber", 165.0, 45.0, 12.0, 3, true, "Matte Black", 299.00, "Gitzo", true, "Tripod", 40.0, false, "G-Lock", 0.9, "5 Years", true, 6, "France", true);
        Stand s4 = new Stand("Plastic", 30.0, 10.0, 2.0, 2, true, "White", 12.99, "Logitech", true, "Desktop", 15.0, false, "Friction", 0.3, "6 Months", true, 2, "China", true);
        Stand s5 = new Stand("Iron", 210.0, 120.0, 50.0, 4, false, "Industrial Gray", 89.00, "Hercules", true, "Quad-leg", 80.0, true, "Safety Pin", 8.2, "3 Years", true, 4, "Germany", false);
        Stand s6 = new Stand("Wood", 120.0, 80.0, 3.0, 3, false, "Mahogany", 150.00, "K&M", false, "Pedestal", 35.0, false, "None", 2.5, "Lifetime", true, 0, "Austria", false);
        Stand s7 = new Stand("Titanium", 190.0, 70.0, 25.0, 3, true, "Metallic", 450.00, "Peak Design", true, "Tripod", 45.0, false, "Lever", 1.1, "Lifetime", true, 9, "USA", true);
        Stand s8 = new Stand("Steel", 100.0, 100.0, 100.0, 4, false, "Black", 55.00, "AmazonBasics", false, "Caster Base", 60.0, true, "Bolt", 12.0, "1 Year", false, 0, "China", false);
        Stand s9 = new Stand("Aluminum", 50.0, 5.0, 1.5, 1, true, "Rose Gold", 19.99, "Satechi", true, "Flat Plate", 12.0, false, "Hinge", 0.5, "1 Year", true, 2, "Taiwan", true);
        Stand s10 = new Stand("Chrome", 175.0, 110.0, 15.0, 3, true, "Chrome", 65.00, "Tama", true, "Double Braced", 55.0, false, "Memory Lock", 4.8, "2 Years", true, 5, "Japan", true);

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();
        s6.display();
        s7.display();
        s8.display();
        s9.display();
        s10.display();
    }
}