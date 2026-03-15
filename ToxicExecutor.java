public class ToxicExecutor {
    public static void main(String[] args) {

        Toxic t1 = new Toxic("Arsenic", "As", 8.5, "Poison", false, 613.0, 817.0, "Solid", false, "Dimercaprol", 763.0, "Garlic-like", "Steel Gray", false, 7.0, "Global Chem", 1, "Encapsulation", 74.92, true);
        Toxic t2 = new Toxic("Mercury", "Hg", 9.0, "Corrosive", false, 356.7, -38.8, "Liquid", false, "Chelation Therapy", 1.0, "Odorless", "Silver", false, 7.0, "Quicksilver Corp", 1, "Hazardous Waste Facility", 200.59, false);
        Toxic t3 = new Toxic("Cyanide", "CN", 10.0, "Highly Toxic", true, 25.7, -13.4, "Gas", false, "Hydroxocobalamin", 1.5, "Bitter Almonds", "Colorless", true, 9.5, "SafetyFirst Ltd", 0, "Chemical Neutralization", 26.02, false);
        Toxic t4 = new Toxic("Benzene", "C6H6", 6.5, "Flammable Liquid", true, 80.1, 5.5, "Liquid", false, "Oxygen Therapy", 930.0, "Sweet/Aromatic", "Clear", false, 7.0, "PetroRefine", 2, "Incineration", 78.11, true);
        Toxic t5 = new Toxic("Chlorine", "Cl2", 7.5, "Oxidizer", false, -34.0, -101.5, "Gas", false, "Sodium Bicarbonate", 0.08, "Pungent/Bleach", "Pale Green", true, 2.0, "CleanPool Co", 2, "Scrubbing", 70.90, false);
        Toxic t6 = new Toxic("Uranium", "U", 9.5, "Radioactive", false, 4131.0, 1132.2, "Solid", true, "Bicarbonate", 100.0, "Odorless", "Metallic Gray", false, 7.0, "NuclearGen", 0, "Deep Geological Repository", 238.03, true);
        Toxic t7 = new Toxic("Formaldehyde", "CH2O", 7.0, "Sensitizer", true, -19.0, -92.0, "Gas", false, "N-Acetylcysteine", 100.0, "Sharp/Suffocating", "Colorless", true, 4.0, "BioFixative", 2, "Oxidation", 30.03, true);
        Toxic t8 = new Toxic("Lead", "Pb", 5.5, "Toxic Heavy Metal", false, 1749.0, 327.5, "Solid", false, "EDTA", 450.0, "Odorless", "Bluish White", false, 7.0, "HeavyMetals Inc", 3, "Recycling/Smelting", 207.2, true);
        Toxic t9 = new Toxic("Ammonia", "NH3", 4.0, "Corrosive Gas", false, -33.3, -77.7, "Gas", false, "Water/Vinegar Wash", 350.0, "Sharp/Pungent", "Colorless", true, 11.6, "FarmFertilizer", 3, "Dilution and Neutralization", 17.03, false);
        Toxic t10 = new Toxic("Carbon Monoxide", "CO", 8.0, "Asphyxiant", true, -191.5, -205.0, "Gas", false, "Pure Oxygen", 1.0, "Odorless", "Colorless", false, 7.0, "IndustrialGases", 1, "Flaring", 28.01, false);

        t1.display();
        t2.display();
        t3.display();
        t4.display();
        t5.display();
        t6.display();
        t7.display();
        t8.display();
        t9.display();
        t10.display();
    }
}