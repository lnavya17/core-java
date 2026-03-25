class Government{
	private String competitiveExamNames[] = new String[9];
	int index;
	
	public boolean addExam(String exam){
		boolean isAdded = false;
		if(exam!=null && !exam.isEmpty()){
			competitiveExamNames[index++] = exam;
			isAdded = true;
		}else{
			System.out.println("Enter valid name");
		}
		return isAdded;
	}
	public void getExams(){
		for(String e:competitiveExamNames){
			System.out.println(e);
		}
	}
}