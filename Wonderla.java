class Wonderla{
	private String waterGames[] = new String[20];
	int index;
	
	public boolean addGame(String game){
		boolean isGameAdded = false;
		if(game != null && !game.isEmpty()){
			waterGames[index] = game;
			index++;
			isGameAdded = true;
		}else{
			System.out.println("Enter valid game");
		}
		return isGameAdded;
	}
	
	public void getGames(){
		for(String game:waterGames){
			System.out.println(game);
		}
	}
}