public class BioReactorExecutor {
    public static void main(String[] args) {
        new BioReactor(12);
        new BioReactor("LB Broth");
        new BioReactor(7.2);
        new BioReactor(300, "E. Coli");
        new BioReactor(85.0, "BioLab-A", 4);
        new BioReactor(5.5, 72);
        new BioReactor("Dr. Smith", true);
    }
}