public class OrbitalSatelliteExecutor {
    public static void main(String[] args) {
       
        OrbitalSatellite sat1 = new OrbitalSatellite(101);
        OrbitalSatellite sat2 = new OrbitalSatellite("Hubble-V2");
        OrbitalSatellite sat3 = new OrbitalSatellite(35786.0);
        OrbitalSatellite sat4 = new OrbitalSatellite(98, "NASA");
        OrbitalSatellite sat5 = new OrbitalSatellite(7.5, "Deep Space Imaging", 12);
        OrbitalSatellite sat6 = new OrbitalSatellite(85.5, 92);
        OrbitalSatellite sat7 = new OrbitalSatellite("Operational", true);
    }
}