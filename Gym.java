class Gym{
	private String gymEquipments[] = new String[16];
	int index;
	
	public boolean addEquipment(String equipment){
		boolean isEquipmentAdd = false;
		if(equipment != null && !equipment.isEmpty()){
			gymEquipments[index] = equipment;
			index++;
			isEquipmentAdd = true;
		}else{
			System.out.println("Enter valid value");
		}
		return isEquipmentAdd;
	}
	
	public void getEquipment(){
		for(String equipment: gymEquipments){
			System.out.println(equipment);
		}
	}
}