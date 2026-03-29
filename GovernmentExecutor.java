class GovernmentExecutor {
    public static void main(String[] args) {

        Government g = new Government();

        g.addExam("UPSC");
        g.addExam("KPSC");
        g.addExam("SSC CGL");
        g.addExam("SSC CHSL");
        g.addExam("IBPS PO");
        g.addExam("IBPS Clerk");
        g.addExam("RRB NTPC");
        g.addExam("NEET");
        g.addExam("JEE");

        System.out.println("All Exams:");
        g.getExams();

        int i = 4;
        String exam = g.getExamByIndex(i);
        System.out.println("Exam at index " + i + " is: " + exam);

        String name = "UPSC";
        int index = g.getIndexByExam(name);
        System.out.println("Index of " + name + " is: " + index);

        System.out.println("Updating exam...");
        boolean isUpdated = g.updateExam("UPSC", "UPSC Civil Services");
        System.out.println("Is updated: " + isUpdated);

        System.out.println("After Update:");
        g.getExams();

        System.out.println("Deleting exam...");
        boolean isDeleted = g.deleteExam("JEE");
        System.out.println("Is deleted: " + isDeleted);

        System.out.println("After Deletion:");
        g.getExams();
    }
}