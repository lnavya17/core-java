public class SmartGridExecutor {
    public static void main(String[] args) {
        new SmartGrid(55);
        new SmartGrid("Pacific Northwest");
        new SmartGrid(450.5);
        new SmartGrid(1200, "Optimal");
        new SmartGrid(0.92, "General Electric", 5000);
        new SmartGrid(220.0, 60);
        new SmartGrid("Admin-01", false);
    }
}