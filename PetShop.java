class PetShop{
	private String petAccessories[] = new String[20];
	int index;
	
	public boolean addAccessory(String accessory){
		boolean isAdded = false;
		if(accessory!=null && !accessory.isEmpty()){
			petAccessories[index++] = accessory;
			isAdded = true;
		}else{
			System.out.println("Enter valid name");
		}
		return isAdded;
	}
	public void getAccessories(){
		for(String a:petAccessories){
			System.out.println(a);
		}
	}
}