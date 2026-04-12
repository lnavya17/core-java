class PrisonExecutorMethod {
    public static void main(String[] args) {

        Criminal criminal = new Criminal();
        criminal.name = "Ramesh";
        criminal.criminalId = 501;
        criminal.crimeType = "Theft";
        criminal.sentenceYears = 5;
        criminal.cellNumber = 12;
        criminal.isHighRisk = false;

        Prison prison = new Prison();
        prison.addCriminal(criminal);

        prison.getCriminal();
    }
}