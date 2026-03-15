public class BrainExecutor {
    public static void main(String[] args) {

        Brain b1 = new Brain(1.4, 86, "Forebrain", 20.5, true, 4, "Left", 1260.0, 40, 60, 25.0, false, 2, "Human", true, 150, 37.0, true, 100, false);
        Brain b2 = new Brain(1.6, 100, "Whole", 25.0, true, 4, "Right", 1400.0, 42, 58, 28.0, false, 3, "Human (Athlete)", true, 180, 37.2, true, 120, false);
        Brain b3 = new Brain(1.2, 70, "Cerebral Cortex", 18.0, false, 4, "Left", 1100.0, 38, 62, 20.0, true, 1, "Human (Elderly)", true, 100, 36.8, true, 80, true);
        Brain b4 = new Brain(1.5, 90, "Frontal Lobe", 22.0, true, 4, "Right", 1300.0, 45, 55, 26.5, false, 2, "Human (Scientist)", true, 160, 37.0, true, 110, false);
        Brain b5 = new Brain(1.7, 120, "Neocortex", 35.0, true, 3, "Bilateral", 1600.0, 44, 56, 40.0, false, 5, "Bottlenose Dolphin", true, 200, 36.5, true, 140, false);
        Brain b6 = new Brain(0.4, 15, "Whole", 5.0, true, 4, "Left", 400.0, 35, 65, 8.0, false, 1, "Chimpanzee", true, 40, 37.5, true, 60, false);
        Brain b7 = new Brain(5.0, 250, "Cerebellum", 45.0, true, 4, "Bilateral", 5000.0, 30, 70, 60.0, false, 10, "African Elephant", true, 300, 36.0, true, 90, false);
        Brain b8 = new Brain(0.1, 1, "Midbrain", 1.5, true, 2, "None", 100.0, 50, 50, 2.0, false, 1, "Domestic Cat", true, 10, 38.5, true, 75, false);
        Brain b9 = new Brain(0.08, 0, "Brainstem", 0.5, true, 2, "None", 80.0, 55, 45, 1.0, false, 1, "Golden Retriever", true, 12, 38.9, true, 70, false);
        Brain b10 = new Brain(1.3, 82, "Temporal Lobe", 19.5, false, 4, "Left", 1200.0, 39, 61, 22.0, true, 2, "Human (Patient)", true, 130, 36.9, false, 85, true);

        b1.display();
        b2.display();
        b3.display();
        b4.display();
        b5.display();
        b6.display();
        b7.display();
        b8.display();
        b9.display();
        b10.display();
    }
}