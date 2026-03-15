public class OrganizerExecutor {
    public static void main(String[] args) {

        Organizer o1 = new Organizer("Plastic", 5, 12.0, 6.0, 4.0, "Clear", true, 15.99, "Sterilite", true, 0, "Desk Stationery", 0.5, true, "Sterilite Corp", 2023, false, "Snap Latch", false, 5);
        Organizer o2 = new Organizer("Wood", 3, 15.0, 10.0, 3.0, "Oak", false, 25.50, "BambooLife", false, 0, "Kitchen Utensils", 1.2, false, "NatureBuild", 2022, true, "None", false, 10);
        Organizer o3 = new Organizer("Metal", 10, 24.0, 18.0, 36.0, "Black", true, 89.99, "Husky", true, 2, "Garage Tools", 15.0, false, "Home Depot", 2024, false, "Key Lock", true, 100);
        Organizer o4 = new Organizer("Fabric", 8, 11.0, 11.0, 11.0, "Grey", true, 12.00, "IKEA", false, 1, "Closet Clothes", 0.3, false, "IKEA Systems", 2023, true, "None", true, 8);
        Organizer o5 = new Organizer("Acrylic", 12, 9.0, 5.0, 3.5, "Transparent Rose Gold", false, 19.99, "LuxBox", false, 0, "Makeup/Cosmetics", 0.4, true, "Lux-Factory", 2023, false, "None", false, 3);
        Organizer o6 = new Organizer("Leather", 2, 8.5, 4.0, 1.0, "Brown", false, 45.00, "Bellroy", true, 4, "Travel Documents", 0.2, false, "Bellroy Ltd", 2024, true, "Zipper", false, 1);
        Organizer o7 = new Organizer("Polypropylene", 24, 18.0, 12.0, 2.0, "Blue", true, 10.99, "ArtBin", true, 0, "Beads/Crafting", 0.6, true, "Flambeau Inc", 2021, false, "Latches", false, 4);
        Organizer o8 = new Organizer("Bamboo", 6, 14.0, 14.0, 2.5, "Natural", false, 22.00, "Seville Classics", false, 0, "Office Drawer", 1.1, false, "Seville Imports", 2022, true, "None", false, 6);
        Organizer o9 = new Organizer("Steel Mesh", 4, 13.0, 9.5, 11.0, "Silver", false, 14.50, "Mind Reader", false, 0, "Paper/File Sorting", 0.8, false, "EMS Mind Reader", 2023, false, "None", true, 12);
        Organizer o10 = new Organizer("Heavy Duty Resin", 1, 40.0, 20.0, 18.0, "Olive Drab", true, 55.00, "Plano", true, 0, "Outdoor/Camping", 5.5, false, "Plano Molding", 2024, false, "Padlock Hole", true, 75);

        o1.display();
        o2.display();
        o3.display();
        o4.display();
        o5.display();
        o6.display();
        o7.display();
        o8.display();
        o9.display();
        o10.display();
    }
}