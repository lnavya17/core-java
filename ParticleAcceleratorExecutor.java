public class ParticleAcceleratorExecutor {
    public static void main(String[] args) {
        new ParticleAccelerator(7);
        new ParticleAccelerator("Baryons");
        new ParticleAccelerator(8.3);
        new ParticleAccelerator(13, "CERN");
        new ParticleAccelerator(0.5, "Calorimeter", 1200);
        new ParticleAccelerator(1e-10, 500);
        new ParticleAccelerator("Higgs Search", true);
    }
}