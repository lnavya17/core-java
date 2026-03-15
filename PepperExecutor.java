public class PepperExecutor {
    public static void main(String[] pepper) {

        Pepper p1 = new Pepper("Bell Pepper", "Green", 0, 150.5, true, "Mexico", 40, 14.0, "Sweet", false, "FreshFarm", 1001, 127.7, "Jalisco", false, 2025, "Bulk", 2.50, "Capsicum annuum", true);
        Pepper p2 = new Pepper("Jalapeño", "Green", 5000, 25.0, true, "USA", 30, 10.5, "Crisp", false, "SpicyHarvest", 1002, 40.2, "Texas", true, 2025, "Plastic Bag", 4.99, "Capsicum annuum", true);
        Pepper p3 = new Pepper("Habanero", "Orange", 200000, 15.0, false, "Mexico", 50, 20.0, "Citrusy", false, "YucatanGold", 1003, 60.5, "Yucatan", true, 2024, "Clamshell", 8.00, "Capsicum chinense", true);
        Pepper p4 = new Pepper("Carolina Reaper", "Red", 2200000, 10.0, true, "USA", 25, 365.0, "Smoky", true, "PuckerButt", 1004, 15.0, "South Carolina", true, 2024, "Glass Jar", 15.50, "Capsicum chinense", true);
        Pepper p5 = new Pepper("Thai Bird's Eye", "Red", 100000, 2.5, false, "Thailand", 15, 7.0, "Sharp", false, "ThaiDirect", 1005, 30.0, "Bangkok", true, 2025, "Vacuum Pack", 6.20, "Capsicum frutescens", true);
        Pepper p6 = new Pepper("Ghost Pepper", "Red", 1000000, 12.0, true, "India", 45, 180.0, "Earthy", true, "AssamSpices", 1006, 20.0, "Assam", true, 2024, "Pouch", 12.99, "Capsicum chinense", true);
        Pepper p7 = new Pepper("Serrano", "Green", 15000, 18.0, true, "Mexico", 35, 12.0, "Biting", false, "AgroFresh", 1007, 45.0, "Puebla", true, 2025, "Crate", 3.75, "Capsicum annuum", true);
        Pepper p8 = new Pepper("Shishito", "Light Green", 100, 8.0, false, "Japan", 20, 8.0, "Mild/Peppery", false, "KyotoVeg", 1008, 25.0, "Kyoto", false, 2025, "Tray", 5.50, "Capsicum annuum", false);
        Pepper p9 = new Pepper("Poblano", "Dark Green", 1500, 100.0, true, "Mexico", 60, 15.0, "Rich", false, "SierraMadre", 1009, 80.0, "Oaxaca", true, 2025, "Mesh Bag", 3.20, "Capsicum annuum", true);
        Pepper p10 = new Pepper("Cayenne", "Red", 40000, 5.0, true, "Guyana", 40, 730.0, "Acidic", true, "SpiceIsland", 1010, 10.0, "Demerara", true, 2023, "Bottle", 7.45, "Capsicum annuum", true);

        p1.display();
        p2.display();
        p3.display();
        p4.display();
        p5.display();
        p6.display();
        p7.display();
        p8.display();
        p9.display();
        p10.display();
    }
}