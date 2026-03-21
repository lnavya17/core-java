class Bogey {
    String bogeyType;
    int capacity;
	
	public Bogey(String bogeyType , int capacity){
		this.bogeyType = bogeyType;
		this.capacity = capacity;
	}

    void getBogeyDetails() {
        System.out.println("Type: " + bogeyType );
		System.out.println("Capacity: " + capacity);
    }
}