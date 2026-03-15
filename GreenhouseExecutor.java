public class GreenhouseExecutor {
    public static void main(String[] args) {
       
        GreenhouseSystem zone = new GreenhouseSystem(5);
        GreenhouseSystem crop = new GreenhouseSystem("Hydroponic Tomatoes");
        GreenhouseSystem moisture = new GreenhouseSystem(65.5);
        GreenhouseSystem lighting = new GreenhouseSystem(14, "Nitrogen-Rich A1");
        GreenhouseSystem climate = new GreenhouseSystem(24.8, "Rainwater Tank", 4);
        GreenhouseSystem atmosphere = new GreenhouseSystem(800.0, 45);
        GreenhouseSystem staff = new GreenhouseSystem("Alex Rivera", true);
    }
}