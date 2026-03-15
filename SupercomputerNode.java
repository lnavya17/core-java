class SupercomputerNode {
    int rackId;
    String cpuType;
    double clockSpeed;
    int coreCount;
    String os;
    double ramSize;
    String cluster;
    int gpuCount;
    double bandwidth;
    int rank;
    String admin;
    boolean isOnline;

    SupercomputerNode(int rackId) {
        this.rackId = rackId;
        System.out.println("ID: " + rackId);
    }

    SupercomputerNode(String cpuType) {
        this.cpuType = cpuType;
        System.out.println("CPU: " + cpuType);
    }

    SupercomputerNode(double clockSpeed) {
        this.clockSpeed = clockSpeed;
        System.out.println("Clock: " + clockSpeed);
    }

    SupercomputerNode(int coreCount, String os) {
        this.coreCount = coreCount;
        this.os = os;
        System.out.println("Cores: " + coreCount + " | OS: " + os);
    }

    SupercomputerNode(double ramSize, String cluster, int gpuCount) {
        this.ramSize = ramSize;
        this.cluster = cluster;
        this.gpuCount = gpuCount;
        System.out.println("RAM: " + ramSize + " | Cluster: " + cluster + " | GPUs: " + gpuCount);
    }

    SupercomputerNode(double bandwidth, int rank) {
        this.bandwidth = bandwidth;
        this.rank = rank;
        System.out.println("BW: " + bandwidth + " | Rank: " + rank);
    }

    SupercomputerNode(String admin, boolean isOnline) {
        this.admin = admin;
        this.isOnline = isOnline;
        System.out.println("Admin: " + admin + " | Online: " + isOnline);
    }
}