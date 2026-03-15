public class WindTunnelExecutor {
    public static void main(String[] args) {
        new WindTunnel(101);
        new WindTunnel("Axial");
        new WindTunnel(300.0);
        new WindTunnel(1200, "Stuttgart");
        new WindTunnel(1.2, "F1-Scale", 12);
        new WindTunnel(50.0, 5000);
        new WindTunnel("Eng. Braun", false);
    }
}