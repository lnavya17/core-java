public class IndustrialRobotExecutor {
    public static void main(String[] args) {
        new IndustrialRobot(101);
        new IndustrialRobot("Kuka-KR6");
        new IndustrialRobot(2.5);
        new IndustrialRobot(50, "KRC4");
        new IndustrialRobot(0.02, "Gigafactory", 6);
        new IndustrialRobot(15.5, 95);
        new IndustrialRobot("Fanuc", true);
    }
}