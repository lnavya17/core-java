public class OrganExecutor {
    public static void main(String[] args) {

        Organ o1 = new Organ("Heart", "Circulatory", 300.0, true, 25.0, true, "Pumping blood", 3, 5.0, false, "Chest", 12.0, 4, true, "Coronary Artery Disease", 0, 10.0, false, "Adult", 12);
        Organ o2 = new Organ("Brain", "Nervous", 1400.0, true, 20.0, false, "Signal processing", 4, 0.75, false, "Cranium", 15.0, 11, true, "Alzheimer's", 0, 20.0, true, "Adult", 12);
        Organ o3 = new Organ("Liver", "Digestive", 1500.0, true, 20.0, true, "Detoxification", 4, 1.4, true, "Abdomen", 20.0, 2, true, "Cirrhosis", 150, 15.0, false, "Adult", 5);
        Organ o4 = new Organ("Lungs", "Respiratory", 900.0, true, 10.0, true, "Gas exchange", 3, 5.0, false, "Thoracic cavity", 25.0, 2, true, "Pneumonia", 10, 5.0, true, "Adult", 8);
        Organ o5 = new Organ("Kidney", "Urinary", 150.0, true, 7.0, true, "Blood filtration", 3, 1.1, false, "Back of Abdomen", 11.0, 1, true, "Nephritis", 20, 8.0, true, "Adult", 4);
        Organ o6 = new Organ("Skin", "Integumentary", 4500.0, true, 2.0, true, "Protection", 3, 0.4, true, "Body Surface", 18000.0, 1000, true, "Dermatitis", 28, 5.0, true, "Adult", 1000000);
        Organ o7 = new Organ("Stomach", "Digestive", 150.0, false, 3.0, false, "Digesting food", 4, 0.5, true, "Upper Abdomen", 25.0, 5, true, "Gastritis", 5, 4.0, false, "Adult", 10);
        Organ o8 = new Organ("Pancreas", "Endocrine", 70.0, true, 5.0, true, "Insulin production", 2, 0.2, false, "Behind Stomach", 15.0, 3, true, "Pancreatitis", 12, 3.0, false, "Adult", 6);
        Organ o9 = new Organ("Spleen", "Lymphatic", 170.0, false, 2.0, false, "Blood filtering", 2, 0.15, false, "Upper Left Abdomen", 12.0, 1, true, "Splenomegaly", 15, 2.0, false, "Adult", 3);
        Organ o10 = new Organ("Bladder", "Urinary", 50.0, false, 1.0, false, "Urine storage", 4, 0.1, false, "Pelvis", 10.0, 2, true, "Cystitis", 100, 1.0, true, "Adult", 4);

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