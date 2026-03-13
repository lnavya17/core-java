class Necklace {

    int id;
    String material;
    double price;
    String color;
    double weight;
    String brand;
    String length;
    boolean adjustable;
    String design;
    String origin;
    String finish;
    String type;
    String claspType;
    String gender;
    int warrantyYears;
    boolean isWaterproof;
    String style;
    String pattern;
    String plating;
    String packaging;

    // Default Constructor
    Necklace(){
        System.out.println("Necklace Default Constructor Created");
    }

    // Parameterized Constructor
    Necklace(int id,String material,double price,String color,double weight,String brand,String length,
             boolean adjustable,String design,String origin,String finish,String type,String claspType,
             String gender,int warrantyYears,boolean isWaterproof,String style,String pattern,
             String plating,String packaging){

        this.id=id;
        this.material=material;
        this.price=price;
        this.color=color;
        this.weight=weight;
        this.brand=brand;
        this.length=length;
        this.adjustable=adjustable;
        this.design=design;
        this.origin=origin;
        this.finish=finish;
        this.type=type;
        this.claspType=claspType;
        this.gender=gender;
        this.warrantyYears=warrantyYears;
        this.isWaterproof=isWaterproof;
        this.style=style;
        this.pattern=pattern;
        this.plating=plating;
        this.packaging=packaging;

		System.out.println("Necklace Details: id=" + id + ", material=" + material + ", price=" + price + ", color=" + color +
    ", weight=" + weight + ", brand=" + brand + ", length=" + length + ", adjustable=" + adjustable +
    ", design=" + design + ", origin=" + origin + ", finish=" + finish + ", type=" + type +
    ", claspType=" + claspType + ", gender=" + gender + ", warrantyYears=" + warrantyYears +
    ", isWaterproof=" + isWaterproof + ", style=" + style + ", pattern=" + pattern +
    ", plating=" + plating + ", packaging=" + packaging);
	}
}