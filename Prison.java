class Prison {
    int prisonId;
    Criminal criminal;

    Prison() {}

    Prison(int prisonId, Criminal criminal) {
        System.out.println("Constructor is started");
        this.prisonId = prisonId;
        this.criminal = criminal;
        System.out.println("Constructor is ended");
    }

    public boolean addCriminal(Criminal criminal) {
        boolean isCriminalAdded = false;
        System.out.println("Add Criminal Method started:");
        this.criminal = criminal;
        isCriminalAdded = true;
        System.out.println("Add Criminal Method ended:");
        return isCriminalAdded;
    }

    public void getCriminal() {
        System.out.println("Criminal info:");
        System.out.println("Name: " + criminal.name);
        System.out.println("Criminal ID: " + criminal.criminalId);
        System.out.println("Crime Type: " + criminal.crimeType);
        System.out.println("Sentence Years: " + criminal.sentenceYears);
        System.out.println("Cell Number: " + criminal.cellNumber);
        System.out.println("Is High Risk: " + criminal.isHighRisk);
    }
}