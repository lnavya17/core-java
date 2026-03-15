public class RocketStageExecutor {
    public static void main(String[] args) {
        new RocketStage(1);
        new RocketStage("RP-1/LOX");
        new RocketStage(7600.0);
        new RocketStage(162, "Merlin 1D");
        new RocketStage(25000.0, "Al-Li Alloy", 150);
        new RocketStage(300.5, 12);
        new RocketStage("Starlink-V2", false);
    }
}