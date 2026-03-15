public class HydroponicExecutor {
    public static void main(String[] args) {
        new HydroponicSystem(5);
        new HydroponicSystem("NFT");
        new HydroponicSystem(1.8);
        new HydroponicSystem(12, "Full Spectrum LED");
        new HydroponicSystem(21.5, "Main Tank", 2);
        new HydroponicSystem(6.2, 8);
        new HydroponicSystem("Farmer Jane", true);
    }
}