public class CellExecutor {
    public static void main(String[] args) {

        Cell c1 = new Cell("Neuron", 100.0, true, 15, 30000.0, false, "Signal Transmission", 8.5, false, 46, 75.0, "None", true, 12.5, "Aerobic", 50000, false, 4.2, "Stellate", false);
        Cell c2 = new Cell("Red Blood Cell", 7.0, false, 0, 120.0, false, "Oxygen Transport", 0.5, false, 0, 65.0, "None", false, 1.0, "Anaerobic", 100, false, 0.0, "Biconcave", false);
        Cell c3 = new Cell("Leaf Mesophyll", 30.0, true, 25, 60.0, false, "Photosynthesis", 12.0, false, 24, 90.0, "Cellulose", true, 15.0, "Phototrophic", 500, true, 3.5, "Rectangular", false);
        Cell c4 = new Cell("E. Coli", 2.0, false, 0, 0.08, true, "Decomposition", 2.1, true, 1, 70.0, "Peptidoglycan", false, 30.0, "Facultative Anaerobe", 200, false, 10.0, "Rod", true);
        Cell c5 = new Cell("Sperm Cell", 5.0, true, 5, 3.0, false, "Reproduction", 15.0, false, 23, 60.0, "None", true, 5.0, "Aerobic", 50, false, 1.2, "Flagellated", true);
        Cell c6 = new Cell("Skin Keratinocyte", 20.0, true, 10, 28.0, false, "Protection", 3.0, true, 46, 70.0, "None", true, 8.0, "Aerobic", 1000, false, 5.5, "Flat", false);
        Cell c7 = new Cell("Cardiac Muscle", 15.0, true, 20, 25000.0, false, "Contraction", 25.0, false, 46, 75.0, "None", true, 10.0, "Aerobic", 2000, false, 3.8, "Cylindrical", false);
        Cell c8 = new Cell("Root Hair", 15.0, true, 12, 14.0, false, "Water Absorption", 4.0, false, 24, 95.0, "Cellulose", true, 7.0, "Aerobic", 800, true, 2.0, "Elongated", false);
        Cell c9 = new Cell("Hepatocyte", 25.0, true, 30, 300.0, false, "Metabolism", 18.0, true, 46, 72.0, "None", true, 20.0, "Aerobic", 15000, false, 12.0, "Polyhedral", false);
        Cell c10 = new Cell("Yeast", 6.0, true, 8, 7.0, false, "Fermentation", 5.0, true, 32, 75.0, "Chitin", true, 25.0, "Fermentative", 400, false, 6.0, "Oval", false);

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