class GovernmentExecutor{
	public static void main(String[] args){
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
		g.getExams();
	}
}