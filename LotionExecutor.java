public class LotionExecutor {
    public static void main(String[] args) {

        Lotion l1 = new Lotion("Aveeno", "Daily Moisturizing", 354.0, 9.50, "Fragrance-Free", true, 0.0, "Dry", false, "Oatmeal", 24, "J&J", 5.0, true, "Pump Bottle", 120, 8.5, true, "Fast", true);
        Lotion l2 = new Lotion("CeraVe", "Moisturizing Cream", 453.0, 15.00, "None", true, 0.0, "Normal to Dry", false, "Ceramides", 36, "L'Oreal", 8.0, true, "Tub", 85, 9.5, true, "Medium", true);
        Lotion l3 = new Lotion("Neutrogena", "Ultra Sheer Sunscreen", 88.0, 11.00, "Fresh", false, 50.0, "All", false, "Avobenzone", 12, "J&J", 2.0, true, "Tube", 200, 4.0, true, "Instant", true);
        Lotion l4 = new Lotion("Bath & Body Works", "Body Lotion", 236.0, 13.50, "Japanese Cherry Blossom", false, 0.0, "Normal", false, "Shea Butter", 24, "L Brands", 12.0, false, "Bottle", 300, 6.5, false, "Slow", false);
        Lotion l5 = new Lotion("Eucerin", "Advanced Repair", 500.0, 12.99, "None", true, 0.0, "Very Dry", false, "Urea", 24, "Beiersdorf", 10.0, false, "Pump Bottle", 60, 9.8, true, "Medium", true);
        Lotion l6 = new Lotion("The Body Shop", "Body Butter", 200.0, 22.00, "British Rose", false, 0.0, "Normal", true, "Rose Extract", 18, "Natura", 25.0, false, "Tub", 45, 8.0, true, "Slow", false);
        Lotion l7 = new Lotion("Cetaphil", "Gentle Skin", 591.0, 14.50, "Unscented", true, 0.0, "Sensitive", false, "Glycerin", 36, "Galderma", 4.0, true, "Pump Bottle", 150, 7.5, true, "Fast", true);
        Lotion l8 = new Lotion("Banana Boat", "Sport Ultra", 236.0, 9.00, "Coconut", false, 30.0, "All", false, "Oxybenzone-free", 36, "Edgewell", 3.0, true, "Squeeze Bottle", 500, 3.0, true, "Fast", false);
        Lotion l9 = new Lotion("Dr. Bronner's", "Organic Lotion", 237.0, 11.99, "Lavender Coconut", true, 0.0, "All", true, "Organic Jojoba Oil", 12, "Dr. Bronner's", 15.0, true, "Pump Bottle", 30, 8.0, true, "Medium", false);
        Lotion l10 = new Lotion("Vaseline", "Intensive Care", 600.0, 7.49, "Cocoa Radiant", false, 0.0, "Dry", false, "Cocoa Butter", 24, "Unilever", 7.0, true, "Large Pump", 400, 7.0, false, "Fast", true);

        l1.display();
        l2.display();
        l3.display();
        l4.display();
        l5.display();
        l6.display();
        l7.display();
        l8.display();
        l9.display();
        l10.display();
    }
}