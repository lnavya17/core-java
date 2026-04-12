class PoliticianExecutorMethod {
    public static void main(String[] args) {

        Voter voter = new Voter();
        voter.name = "Rahul";
        voter.voterId = 2025;
        voter.age = 25;
        voter.constituency = "Bangalore South";
        voter.hasVoted = true;
        voter.preferredParty = "ABC Party";

        Politician politician = new Politician();
        politician.addVoter(voter);

        politician.getVoter();
    }
}