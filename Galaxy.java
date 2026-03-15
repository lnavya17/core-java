class Galaxy {
    int id;
    String name;
    double distance;
    int stars;
    String type;
    double mass;
	String constellation;
    int diameter;
	double brightness;
    int discoveredYear;
    String discoveredBy;
    boolean visible;
	
	Galaxy(int id){
		this.id = id;
		System.out.println("Galaxy Id:"+id);
	}
	
	Galaxy(String name){
		this.name=name;
		System.out.println("Galaxy name:"+name);
	}
	
	Galaxy(double distance){
		this.distance=distance;
		System.out.println("Distance: "+distance);
	}
	
	Galaxy(int stars,String type){
		this.stars=stars;
		this.type=type;
		System.out.println("Stare: "+stars);
		System.out.println("Type : "+type);
	}
	
	Galaxy(double mass,String constellation,int diameter){
		this.mass=mass;
		this.constellation=constellation;
		this.diameter=diameter;
		System.out.println("Mass:"+mass);
		System.out.println("Constellation:"+constellation);
		System.out.println("Diameter:"+diameter);
	}
	
	Galaxy(double brightness,int discoveredYear){
		this.brightness=brightness;
		this.discoveredYear=discoveredYear;
		System.out.println("Brightness:"+brightness);
		System.out.println("Discovered Year:"+discoveredYear);
	}
	
	Galaxy(String discoveredBy,boolean visible){
		this.discoveredBy=discoveredBy;
		this.visible=visible;
		System.out.println("Discovered by:"+discoveredBy);
		System.out.println("Visible: "+visible);
	}
	
	
}