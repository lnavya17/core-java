class CricBuz{
	private String teamNames[] = new String[8];
	int index;

	public boolean addTeamName(String name){
		boolean isTeamAdded = false;
		if(name!=null && !name.isEmpty()){
			teamNames[index++] = name;
			isTeamAdded = true;
		}else{
			System.out.println("Enter valid team Name");
		}
		return isTeamAdded;
	}
	public void getTeamNames(){
		for(String team:teamNames){
			System.out.println(team);
		}
	}
}