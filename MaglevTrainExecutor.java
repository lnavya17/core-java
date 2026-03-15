public class MaglevTrainExecutor {
    public static void main(String[] args) {
        new MaglevTrain(1001);
        new MaglevTrain("Blue Line");
        new MaglevTrain(15.0);
        new MaglevTrain(8, "Linear Induction");
        new MaglevTrain(431.0, "Shanghai", 5);
        new MaglevTrain(1435.0, 500);
        new MaglevTrain("Cap. Rogers", true);
    }
}