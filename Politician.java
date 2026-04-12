class Politician {
    int politicianId;
    Voter voter;

    Politician() {}

    Politician(int politicianId, Voter voter) {
        System.out.println("Constructor is started");
        this.politicianId = politicianId;
        this.voter = voter;
        System.out.println("Constructor is ended");
    }

    public boolean addVoter(Voter voter) {
        boolean isVoterAdded = false;
        System.out.println("Add Voter Method started:");
        this.voter = voter;
        isVoterAdded = true;
        System.out.println("Add Voter Method ended:");
        return isVoterAdded;
    }

    public void getVoter() {
        System.out.println("Voter info:");
        System.out.println("Voter Name: " + voter.name);
        System.out.println("Voter ID: " + voter.voterId);
        System.out.println("Age: " + voter.age);
        System.out.println("Constituency: " + voter.constituency);
        System.out.println("Has Voted: " + voter.hasVoted);
        System.out.println("Preferred Party: " + voter.preferredParty);
    }
}