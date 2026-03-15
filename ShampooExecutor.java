public class ShampooExecutor {
    public static void main(String[] args) {

        Shampoo s1 = new Shampoo("Head & Shoulders", "Cool Menthol", 400.0, 5.99, "Oily", false, 5.5, "P&G", 24, "Pyrithione Zinc", false, true, "Plastic", 1.03, 3000, false, "White", 85.5, true, 1001);
        Shampoo s2 = new Shampoo("Pantene Pro-V", "Floral", 350.0, 4.50, "Dry", false, 6.0, "P&G", 36, "Pro-Vitamin B5", true, false, "Recycled Plastic", 1.02, 2500, false, "Pearlescent White", 80.0, true, 2045);
        Shampoo s3 = new Shampoo("Shea Moisture", "Coconut & Hibiscus", 384.0, 11.99, "Curly", true, 5.0, "Unilever", 12, "Shea Butter", true, false, "Plastic", 1.05, 4500, true, "Cream", 70.0, true, 3092);
        Shampoo s4 = new Shampoo("L'Oreal Professional", "Citrus", 300.0, 22.00, "Color-Treated", true, 5.5, "L'Oreal", 24, "Resveratrol", false, false, "Premium Plastic", 1.01, 2800, false, "Transparent", 88.0, true, 4051);
        Shampoo s5 = new Shampoo("Nizoral", "Medicinal", 200.0, 15.50, "All", false, 6.5, "Johnson & Johnson", 24, "Ketoconazole", false, true, "Plastic", 1.08, 3500, false, "Blue", 75.0, true, 5011);
        Shampoo s6 = new Shampoo("Aveeno Pure", "Fresh Apple", 354.0, 8.99, "Sensitive Scalp", true, 5.2, "J&J", 18, "Oat Extract", false, false, "BPA-Free Plastic", 1.02, 2200, true, "Clear", 90.0, true, 6077);
        Shampoo s7 = new Shampoo("TRESemmé", "Classic", 500.0, 6.50, "Normal", false, 6.0, "Unilever", 36, "Keratin", true, false, "Plastic", 1.04, 3200, false, "White", 82.0, true, 7023);
        Shampoo s8 = new Shampoo("Ethique Bar", "Lavender", 110.0, 15.00, "Dry", true, 5.0, "Ethique Ltd", 18, "Coconut Oil", false, false, "Compostable Paper", 1.20, 0, true, "Purple", 10.0, true, 8044);
        Shampoo s9 = new Shampoo("Briogeo", "Banana", 369.0, 28.00, "Thin", true, 5.8, "Briogeo Hair Care", 12, "Biotin", false, false, "Plastic", 1.03, 2600, true, "Yellow", 84.0, true, 9081);
        Shampoo s10 = new Shampoo("Johnson's Baby", "Honey", 500.0, 3.99, "Baby Hair", true, 7.0, "J&J", 36, "No-More-Tears Formula", false, false, "Plastic", 1.00, 1800, false, "Golden", 95.0, true, 1012);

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