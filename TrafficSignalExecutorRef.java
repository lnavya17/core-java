class TrafficSignalExecutorRef {
    public static void main(String[] args) {

        Cop cop = new Cop();
        cop.name = "Ravi Kumar";
        cop.badgeNumber = 1234;
        cop.rank = "Inspector";
        cop.shift = "Morning";
        cop.experience = 10;
        cop.onDuty = true;

        TrafficSignal signal = new TrafficSignal();
        signal.cop = cop;

        signal.getCop();
    }
}