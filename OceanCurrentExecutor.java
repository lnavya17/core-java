public class OceanCurrentExecutor {
    public static void main(String[] args) {
        new OceanCurrent(5001);
        new OceanCurrent("Gulf Stream");
        new OceanCurrent(1200.5);
        new OceanCurrent(5, "North Atlantic");
        new OceanCurrent(35.2, "Atlantic", 120);
        new OceanCurrent(18.5, 45);
        new OceanCurrent("NOAA", true);
    }
}