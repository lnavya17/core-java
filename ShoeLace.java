class ShoeLace {

    int id;
    String color;
    String material;
    int length;
    String brand;
    double price;
    String style;
    boolean waterproof;
    String origin;
    String packaging;

    // Default Constructor
    ShoeLace(){
        System.out.println("ShoeLace Default Constructor Created");
    }

    // Parameterized Constructor
    ShoeLace(int id,String color,String material,int length,String brand,double price,
             String style,boolean waterproof,String origin,String packaging){

        this.id=id;
        this.color=color;
        this.material=material;
        this.length=length;
        this.brand=brand;
        this.price=price;
        this.style=style;
        this.waterproof=waterproof;
        this.origin=origin;
        this.packaging=packaging;

        System.out.println("ShoeLace Details: id=" + id + ", color=" + color + ", material=" + material +", length=" + length + ", brand=" + brand + ", price=" + price +", style=" + style + ", waterproof=" + waterproof +", origin=" + origin + ", packaging=" + packaging);
    }
}