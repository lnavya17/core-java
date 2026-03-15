public class SeismicSensorExecutor {
    public static void main(String[] args) {
        new SeismicSensor(202);
        new SeismicSensor("Broadband");
        new SeismicSensor(3.5);
        new SeismicSensor(500, "San Andreas");
        new SeismicSensor(6.2, "GlobalNet", 85);
        new SeismicSensor(10.5, 100);
        new SeismicSensor("USGS", false);
    }
}