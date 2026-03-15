public class AtmosphericDroneExecutor {
    public static void main(String[] args) {
        new AtmosphericDrone(44);
        new AtmosphericDrone("Fixed Wing");
        new AtmosphericDrone(15000.0);
        new AtmosphericDrone(5000, "Lidar Sensor");
        new AtmosphericDrone(15.5, "Amazon Basin", 4);
        new AtmosphericDrone(12.5, 500);
        new AtmosphericDrone("Sky-Captain", true);
    }
}