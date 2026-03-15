public class ConditionerExecutor {
    public static void main(String[] args) {

        Conditioner c1 = new Conditioner("Olaplex", "Damaged", 30.00, 250.0, false, "Bis-Aminopropyl", 5, 4.5, true, "Olaplex Inc", true, 10, "Sweet Citrus", false, 0.5, "24 Months", true, 9.0, "Thick", 150);
        Conditioner c2 = new Conditioner("Pantene", "All", 5.50, 400.0, false, "Argan Oil", 3, 5.5, true, "P&G", false, 6, "Floral", false, 2.5, "36 Months", false, 8.5, "Medium", 500);
        Conditioner c3 = new Conditioner("Moroccanoil", "Dry", 28.00, 200.0, false, "Argan Oil", 10, 5.0, true, "Moroccanoil Israel", true, 9, "Exotic Amber", true, 1.2, "18 Months", true, 7.5, "Very Thick", 80);
        Conditioner c4 = new Conditioner("Shea Moisture", "Curly", 12.99, 384.0, true, "Shea Butter", 0, 4.8, true, "Unilever", false, 10, "Coconut", true, 0.0, "12 Months", true, 6.0, "Creamy", 200);
        Conditioner c5 = new Conditioner("L'Oreal Elvive", "Color-Treated", 4.99, 300.0, false, "Linseed Oil", 2, 5.2, true, "L'Oreal", true, 7, "Fruit Punch", false, 2.0, "24 Months", true, 9.5, "Fluid", 340);
        Conditioner c6 = new Conditioner("Briogeo", "Thin/Fine", 26.00, 236.0, false, "Rosehip Oil", 3, 5.5, true, "Briogeo", false, 5, "Clean Herbal", true, 0.0, "12 Months", true, 9.0, "Light", 120);
        Conditioner c7 = new Conditioner("Tresemme", "Frizzy", 6.00, 500.0, false, "Keratin", 3, 5.8, false, "Unilever", false, 6, "Professional Salon", false, 3.0, "36 Months", false, 8.0, "Medium", 410);
        Conditioner c8 = new Conditioner("Aveeno", "Sensitive Scalp", 8.49, 354.0, false, "Oat Oil", 4, 5.0, true, "J&J", false, 8, "Fresh Air", true, 0.5, "24 Months", true, 8.8, "Medium-Thick", 250);
        Conditioner c9 = new Conditioner("Aveda", "Normal", 32.00, 200.0, true, "Jojoba Oil", 0, 4.2, true, "Estee Lauder", true, 7, "Peppermint", true, 0.0, "18 Months", true, 10.0, "Lightweight", 95);
        Conditioner c10 = new Conditioner("Redken Extreme", "Brittle", 24.00, 250.0, false, "Protein Complex", 5, 5.3, true, "L'Oreal", true, 9, "Sweet Berry", false, 1.8, "24 Months", true, 8.2, "Thick", 180);

        c1.display();
        c2.display();
        c3.display();
        c4.display();
        c5.display();
        c6.display();
        c7.display();
        c8.display();
        c9.display();
        c10.display();
    }
}