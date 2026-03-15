public class SupercomputerExecutor {
    public static void main(String[] args) {
        new SupercomputerNode(4096);
        new SupercomputerNode("EPYC 7763");
        new SupercomputerNode(3.5);
        new SupercomputerNode(64, "CentOS");
        new SupercomputerNode(512.0, "Summit", 8);
        new SupercomputerNode(100.0, 1);
        new SupercomputerNode("SysAdmin", true);
    }
}