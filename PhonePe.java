class PhonePe{
	private String insuranceNames[] = new String[27];
	int index;
	
	public boolean addInsurance(String insurance){
		boolean isInsurenceAdd = false;
		if(insurance != null && !insurance.isEmpty()){
			insuranceNames[index] = insurance;
			index++;
			isInsurenceAdd = true;
		}else{
			System.out.println("Enter valid value");
		}
		return isInsurenceAdd;
	}
	
	public void getInsurance(){
		for(String insurance: insuranceNames){
			System.out.println(insurance);
		}
	}
}