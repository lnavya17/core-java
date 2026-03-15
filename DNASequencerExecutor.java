public class DNASequencerExecutor {
    public static void main(String[] args) {
        new DNASequencer(808);
        new DNASequencer("Nanopore");
        new DNASequencer(99.9);
        new DNASequencer(150, "Illumina");
        new DNASequencer(2.5, "Genomics Lab", 8);
        new DNASequencer(37.0, 24);
        new DNASequencer("Alice", true);
    }
}