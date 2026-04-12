class TrafficSignal {
    int signalId;
    Cop cop;

    TrafficSignal() {}

    TrafficSignal(int signalId, Cop cop) {
        System.out.println("Constructor is started");
        this.signalId = signalId;
        this.cop = cop;
        System.out.println("Constructor is ended");
    }

    public boolean addCop(Cop cop) {
        boolean isCopAdded = false;
        System.out.println("Add Cop Method started:");
        this.cop = cop;
        isCopAdded = true;
        System.out.println("Add Cop Method ended:");
        return isCopAdded;
    }

    public void getCop() {
        System.out.println("Cop info:");
        System.out.println("Cop Name: " + cop.name);
        System.out.println("Badge Number: " + cop.badgeNumber);
        System.out.println("Rank: " + cop.rank);
        System.out.println("Shift: " + cop.shift);
        System.out.println("Experience (years): " + cop.experience);
        System.out.println("On Duty: " + cop.onDuty);
    }
}