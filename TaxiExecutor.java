public class TaxiExecutor {
    public static void main(String[] args) {
        new AutonomousTaxi(991);
        new AutonomousTaxi("Waymo Gen 5");
        new AutonomousTaxi(120.5);
        new AutonomousTaxi(85, "Phoenix");
        new AutonomousTaxi(25.50, "Alphabet", 5);
        new AutonomousTaxi(35.0, 4);
        new AutonomousTaxi("Available", false);
    }
}