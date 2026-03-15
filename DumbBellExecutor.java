public class DumbBellExecutor {
    public static void main(String[] args) {

        DumbBell d1 = new DumbBell(5.0, "Vinyl", "Smooth", "Decathlon", false, "Hexagonal", 2.5, 15.00, "Blue", true, 0, 20.0, "Domyos", true, 12, "Matte", true, 10.2, "Bicep Curls", false);
        DumbBell d2 = new DumbBell(20.0, "Cast Iron", "Knurled", "Rogue", false, "Round", 3.2, 85.00, "Black", false, 0, 35.0, "Rogue Fitness", true, 60, "Powder Coat", false, 20.5, "Full Body", true);
        DumbBell d3 = new DumbBell(24.0, "Steel", "Contoured", "Bowflex", true, "Specialty", 3.5, 399.00, "Black/Red", true, 2, 40.0, "Nautilus Inc", false, 24, "Glossy", true, 52.0, "Versatile Training", true);
        DumbBell d4 = new DumbBell(10.0, "Rubber", "Textured", "Reebok", false, "Hexagonal", 2.8, 45.00, "Black", true, 0, 25.0, "Adidas Group", true, 12, "Rubberized", true, 20.5, "Shoulder Press", false);
        DumbBell d5 = new DumbBell(2.5, "Neoprene", "Easy Grip", "Cap Barbell", false, "Bone Shape", 2.0, 10.00, "Pink", true, 0, 15.0, "Cap Fitness", true, 6, "Soft Finish", true, 5.2, "Aerobics", false);
        DumbBell d6 = new DumbBell(50.0, "Urethane", "Straight Knurled", "Eleiko", false, "Round", 3.5, 450.00, "Black/Blue", true, 0, 38.0, "Eleiko Sport", true, 120, "Premium Urethane", false, 50.5, "Heavy Lifting", true);
        DumbBell d7 = new DumbBell(15.0, "Chrome", "Diamond Knurl", "York", false, "Round", 3.0, 75.00, "Silver", false, 0, 30.0, "York Barbell", true, 36, "Polished Chrome", true, 30.8, "Tricep Extensions", false);
        DumbBell d8 = new DumbBell(32.5, "Cast Iron", "Knurled", "Titan Fitness", true, "Plate Loaded", 2.5, 120.00, "Gray", false, 4, 45.0, "Titan", false, 12, "Industrial", false, 34.0, "Deadlifts", false);
        DumbBell d9 = new DumbBell(12.5, "Iron", "Standard", "Amazon Basics", false, "Hexagonal", 2.7, 35.00, "Black", true, 0, 28.0, "Cloudtail", true, 12, "Enamel", true, 25.5, "Chest Flyes", false);
        DumbBell d10 = new DumbBell(40.0, "Rubber", "Anti-Slip", "Hammer Strength", false, "Round", 3.4, 210.00, "Black/Yellow", true, 0, 36.0, "Life Fitness", true, 48, "Professional", false, 40.5, "Rows", true);

        d1.display();
        d2.display();
        d3.display();
        d4.display();
        d5.display();
        d6.display();
        d7.display();
        d8.display();
        d9.display();
        d10.display();
    }
}