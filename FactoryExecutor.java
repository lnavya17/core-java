public class FactoryExecutor {
    public static void main(String[] args) {

        Machine m1 = new Machine("CNC Lathe","Electric",45);
        Factory f1 = new Factory(3001,"Precision Dynamics","Detroit",m1);
        f1.getFactoryDetails();
        System.out.println("-------------------------");

        Machine m2 = new Machine("Stamping Press","Hydraulic",120);
        Factory f2 = new Factory(3002,"Hydro-Press Works","Stuttgart",m2);
        f2.getFactoryDetails();
        System.out.println("-------------------------");

        Machine m3 = new Machine("Assembly Robot","Pneumatic",300);
        Factory f3 = new Factory(3003,"Air-Tech Systems","Tokyo",m3);
        f3.getFactoryDetails();
        System.out.println("-------------------------");

        Machine m4 = new Machine("Arc Furnace","Electric",15);
        Factory f4 = new Factory(3004,"Global Steel","Jamshedpur",m4);
        f4.getFactoryDetails();
        System.out.println("-------------------------");

        Machine m5 = new Machine("Hammer Forge","Pneumatic",60);
        Factory f5 = new Factory(3005,"Titan Forge","Sheffield",m5);
        f5.getFactoryDetails();
        System.out.println("-------------------------");

        Machine m6 = new Machine("Lithography","Electric",800);
        Factory f6 = new Factory(3006,"Nano Circuits","Hsinchu",m6);
        f6.getFactoryDetails();
        System.out.println("-------------------------");

        Machine m7 = new Machine("Injection Molder","Hydraulic",500);
        Factory f7 = new Factory(3007,"Oceanic Plastics","Singapore",m7);
        f7.getFactoryDetails();
        System.out.println("-------------------------");

        Machine m8 = new Machine("Power Loom","Electric",250);
        Factory f8 = new Factory(3008,"Vertex Textiles","Dhaka",m8);
        f8.getFactoryDetails();
        System.out.println("-------------------------");

        Machine m9 = new Machine("3D Bio-Printer","Electric",5);
        Factory f9 = new Factory(3009,"Bio-Med Fab","Basel",m9);
        f9.getFactoryDetails();
        System.out.println("-------------------------");

        Machine m10 = new Machine("Paint Sprayer","Pneumatic",25);
        Factory f10 = new Factory(3010,"Northern Motors","Munich",m10);
        f10.getFactoryDetails();
        System.out.println("-------------------------");

        Machine m11 = new Machine("Panel Laminator","Electric",100);
        Factory f11 = new Factory(3011,"Solaris Energy","Phoenix",m11);
        f11.getFactoryDetails();
        System.out.println("-------------------------");

        Machine m12 = new Machine("Cargo Lift","Hydraulic",40);
        Factory f12 = new Factory(3012,"Heavy Lift Co","Shanghai",m12);
        f12.getFactoryDetails();
        System.out.println("-------------------------");

        Machine m13 = new Machine("Glass Blower","Electric",80);
        Factory f13 = new Factory(3013,"Alpine Glass","Venice",m13);
        f13.getFactoryDetails();
        System.out.println("-------------------------");

        Machine m14 = new Machine("Laser Cutter","Electric",150);
        Factory f14 = new Factory(3014,"Rapid Prototypes","Austin",m14);
        f14.getFactoryDetails();
        System.out.println("-------------------------");

        Machine m15 = new Machine("Grain Miller","Electric",1000);
        Factory f15 = new Factory(3015,"Emerald Mills","Dublin",m15);
        f15.getFactoryDetails();
        System.out.println("-------------------------");

        Machine m16 = new Machine("SMT Machine","Electric",5000);
        Factory f16 = new Factory(3016,"Cyber-Core","Seoul",m16);
        f16.getFactoryDetails();
        System.out.println("-------------------------");

        Machine m17 = new Machine("Drill Rig","Hydraulic",10);
        Factory f17 = new Factory(3017,"Deep Drill Ops","Oslo",m17);
        f17.getFactoryDetails();
        System.out.println("-------------------------");

        Machine m18 = new Machine("Rivet Gun","Pneumatic",1200);
        Factory f18 = new Factory(3018,"Cloud Aero","Seattle",m18);
        f18.getFactoryDetails();
        System.out.println("-------------------------");

        Machine m19 = new Machine("Vacuum Sealer","Pneumatic",600);
        Factory f19 = new Factory(3019,"Pioneer Packaging","Melbourne",m19);
        f19.getFactoryDetails();
        System.out.println("-------------------------");

        Machine m20 = new Machine("Chocolate Temperer","Electric",200);
        Factory f20 = new Factory(3020,"Grand Confectionery","Brussels",m20);
        f20.getFactoryDetails();
        System.out.println("-------------------------");
    }
}