class NutritionTable {
	private int id;
	private String foodName;
	private double calories;
	private double protein;
	private double fat;
	private double carbohydrates;
	private String servingSize;

	public void setId(int id){
		this.id = id;
	}
	
	public int getId(){
		return this.id;
	}

	public void setFoodName(String foodName){
		this.foodName = foodName;
	}
	
	public String getFoodName(){
		return this.foodName;
	}

	public void setCalories(double calories){
		this.calories = calories;
	}
	
	public double getCalories(){
		return this.calories;
	}

	public void setProtein(double protein){
		this.protein = protein;
	}
	
	public double getProtein(){
		return this.protein;
	}

	public void setFat(double fat){
		this.fat = fat;
	}
	
	public double getFat(){
		return this.fat;
	}

	public void setCarbohydrates(double carbohydrates){
		this.carbohydrates = carbohydrates;
	}
	
	public double getCarbohydrates(){
		return this.carbohydrates;
	}

	public void setServingSize(String servingSize){
		this.servingSize = servingSize;
	}
	
	public String getServingSize(){
		return this.servingSize;
	}
}