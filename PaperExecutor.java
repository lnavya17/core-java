public class PaperExecutor {
    public static void main(String[] paper) {

        Paper p1 = new Paper(80, "Bond", "Matte", 21.0, 29.7, "White", true, 90, 96.0, "International Paper", 500, 5.99, true, "Long", 5, "Uncoated", 0.1, 1, "HP Office", false);
        Paper p2 = new Paper(200, "Cardstock", "Glossy", 21.6, 27.9, "Cream", false, 99, 92.0, "Domtar", 100, 12.50, true, "Short", 10, "UV Coating", 0.25, 3, "Hammermill", false);
        Paper p3 = new Paper(120, "Vellum", "Satin", 22.9, 32.4, "Translucent", false, 40, 80.0, "Canson", 50, 25.00, true, "Long", 15, "None", 0.15, 2, "Artist Series", true);
        Paper p4 = new Paper(300, "Watercolor", "Cold Press", 56.0, 76.0, "Extra White", true, 100, 98.0, "Arches", 10, 45.00, true, "Neutral", 20, "Gelatin Sized", 0.4, 5, "Heritage", true);
        Paper p5 = new Paper(70, "Newsprint", "Rough", 61.0, 91.0, "Off-White", true, 80, 60.0, "Norpac", 1000, 15.00, false, "Long", 2, "None", 0.08, 0, "DailyPrint", false);
        Paper p6 = new Paper(100, "Kraft", "Coarse", 30.0, 100.0, "Brown", true, 95, 20.0, "Mondi", 1, 2.00, false, "Long", 8, "Wax", 0.18, 4, "EcoWrap", false);
        Paper p7 = new Paper(150, "Photo", "High Gloss", 10.2, 15.2, "Bright White", false, 100, 99.0, "Epson", 20, 18.99, true, "Long", 7, "Microporous", 0.22, 5, "UltraPremium", false);
        Paper p8 = new Paper(90, "Parchment", "Antique", 21.0, 29.7, "Gold", false, 85, 75.0, "Southworth", 100, 14.50, true, "Long", 50, "None", 0.12, 1, "ResumeLine", false);
        Paper p9 = new Paper(250, "Bristol", "Plate", 48.0, 61.0, "White", false, 98, 94.0, "Strathmore", 25, 30.00, true, "Neutral", 15, "Clay", 0.3, 2, "Series 500", false);
        Paper p10 = new Paper(115, "Magazine", "Silk", 20.0, 27.0, "White", true, 92, 88.0, "Sappi", 5000, 250.00, false, "Long", 3, "Aqueous", 0.09, 2, "PubliPress", false);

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