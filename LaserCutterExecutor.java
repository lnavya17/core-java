public class LaserCutterExecutor {
    public static void main(String[] args) {
        new LaserCutter(33);
        new LaserCutter("CO2");
        new LaserCutter(4000.0);
        new LaserCutter(1000, "Stainless Steel");
        new LaserCutter(0.001, "AutoParts Inc", 2);
        new LaserCutter(1.5, 20000);
        new LaserCutter("MasterTech", true);
    }
}