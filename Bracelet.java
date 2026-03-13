class Bracelet {

    int id;
    String material;
    double price;
    String color;
    double weight;
    String brand;
    String size;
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
    Bracelet(){
        System.out.println("Bracelet Default Constructor Created");
    }

    // Parameterized Constructor
    Bracelet(int id,String material,double price,String color,double weight,String brand,String size,boolean adjustable,
    String design,String origin,String finish,String type,String claspType,String gender,int warrantyYears,
    boolean isWaterproof,String style,String pattern,String plating,String packaging){

        this.id=id;
        this.material=material;
        this.price=price;
        this.color=color;
        this.weight=weight;
        this.brand=brand;
        this.size=size;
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

        System.out.println("Id:"+id+"  Material:"+material+"  Price:"+price+" Color:"+color+"  Weight:"+weight+"  Brand:"+brand+"  Size:"+size+"  Adjustable:"+adjustable+"  Design:"+design+"  Origin:"+origin+"  Finish:"+finish+"  Type:"+type+"  ClaspType:"+claspType);
    }
}