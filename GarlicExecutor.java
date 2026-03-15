public class GarlicExecutor {
    public static void main(String[] args) {

        Garlic g1 = new Garlic("California White", 12, 0.05, "USA", 7.5, true, "2025-06-15", 5.5, 180, "Mild and Savory", false, 12.50, "Low", 31, 2.1, "Sunset Farms", false, 85, "Cool Dry Storage", false);
        Garlic g2 = new Garlic("Purple Stripe", 8, 0.06, "Georgia", 8.2, true, "2025-07-10", 6.0, 120, "Sweet and Garlicky", false, 18.00, "Medium", 28, 2.5, "Caucasus Roots", false, 92, "Hanging Braids", false);
        Garlic g3 = new Garlic("Elephant Garlic", 5, 0.25, "USA", 2.1, false, "2025-08-01", 10.5, 90, "Extremely Mild", false, 15.00, "High", 20, 0.8, "Giant Bulbs Co.", false, 40, "Refrigeration", false);
        Garlic g4 = new Garlic("Spanish Roja", 10, 0.04, "Spain", 9.5, true, "2025-06-20", 5.0, 150, "Hot and Spicy", false, 22.50, "Low", 35, 3.2, "Iberian Harvest", false, 98, "Dehydration", false);
        Garlic g5 = new Garlic("Black Garlic", 12, 0.04, "Korea", 1.0, true, "2024-12-10", 4.5, 365, "Balsamic and Sweet", true, 65.00, "Sticky", 15, 1.5, "Seoul Fermentations", false, 250, "Fermentation", false);
        Garlic g6 = new Garlic("Music", 6, 0.07, "Canada", 6.8, true, "2025-07-25", 6.5, 200, "Robust and Musky", false, 20.00, "Medium", 30, 2.3, "Ontario Greens", false, 88, "Root Cellar", false);
        Garlic g7 = new Garlic("Siberian", 7, 0.05, "Russia", 8.9, false, "2025-08-15", 5.2, 140, "Intense and Sharp", false, 14.50, "Low", 33, 2.9, "Taiga Farm", false, 95, "Curing", false);
        Garlic g8 = new Garlic("Inchelium Red", 15, 0.08, "USA", 5.5, true, "2025-06-30", 7.0, 180, "Mild and Creamy", false, 16.75, "Medium", 29, 1.9, "Native Harvest", false, 80, "Room Temp", false);
        Garlic g9 = new Garlic("Chesnok Red", 9, 0.06, "Uzbekistan", 7.0, true, "2025-07-05", 5.8, 150, "Sweet when Roasted", false, 19.50, "Low", 27, 2.4, "Central Valley Spices", false, 90, "Freezing", false);
        Garlic g10 = new Garlic("Smoked Garlic", 10, 0.05, "France", 7.0, false, "2025-05-10", 5.4, 120, "Woody and Smoky", false, 28.00, "Very Low", 25, 2.0, "L'Artisan", true, 82, "Smoking", false);

        g1.display();
        g2.display();
        g3.display();
        g4.display();
        g5.display();
        g6.display();
        g7.display();
        g8.display();
        g9.display();
        g10.display();
    }
}