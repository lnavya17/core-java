class ElectricalShop{
	private String appliancesName[] = new String[20];
	int index;
	
	public boolean addAppliance(String appliance){
		boolean isApplianceAdded = false;
		if(appliance!=null && !appliance.isEmpty()){
			appliancesName[index++] = appliance;
			isApplianceAdded=true;
		}else{
			System.out.println("Enter valid name");
		}
		return isApplianceAdded;
	}
	public void getAppliances(){
		for(String appliance:appliancesName){
			System.out.println(appliance);
		}
	}
}