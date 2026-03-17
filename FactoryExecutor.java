public class FactoryExecutor {
	public static void main(String[] args) {

		Factory f1 = new Factory();
		f1.factoryCode = 3001;
		f1.factoryName = "Precision Dynamics";
		f1.city = "Detroit";
		Machine m1 = new Machine();
		m1.machineType = "CNC Lathe";
		m1.powerSource = "Electric";
		m1.productionRate = 45;
		f1.machine = m1;
		f1.getFactoryDetails();

		Factory f2 = new Factory();
		f2.factoryCode = 3002;
		f2.factoryName = "Hydro-Press Works";
		f2.city = "Stuttgart";
		Machine m2 = new Machine();
		m2.machineType = "Stamping Press";
		m2.powerSource = "Hydraulic";
		m2.productionRate = 120;
		f2.machine = m2;
		f2.getFactoryDetails();

		Factory f3 = new Factory();
		f3.factoryCode = 3003;
		f3.factoryName = "Air-Tech Systems";
		f3.city = "Tokyo";
		Machine m3 = new Machine();
		m3.machineType = "Assembly Robot";
		m3.powerSource = "Pneumatic";
		m3.productionRate = 300;
		f3.machine = m3;
		f3.getFactoryDetails();

		Factory f4 = new Factory();
		f4.factoryCode = 3004;
		f4.factoryName = "Global Steel";
		f4.city = "Jamshedpur";
		Machine m4 = new Machine();
		m4.machineType = "Arc Furnace";
		m4.powerSource = "Electric";
		m4.productionRate = 15;
		f4.machine = m4;
		f4.getFactoryDetails();

		Factory f5 = new Factory();
		f5.factoryCode = 3005;
		f5.factoryName = "Titan Forge";
		f5.city = "Sheffield";
		Machine m5 = new Machine();
		m5.machineType = "Hammer Forge";
		m5.powerSource = "Pneumatic";
		m5.productionRate = 60;
		f5.machine = m5;
		f5.getFactoryDetails();

		Factory f6 = new Factory();
		f6.factoryCode = 3006;
		f6.factoryName = "Nano Circuits";
		f6.city = "Hsinchu";
		Machine m6 = new Machine();
		m6.machineType = "Lithography";
		m6.powerSource = "Electric";
		m6.productionRate = 800;
		f6.machine = m6;
		f6.getFactoryDetails();

		Factory f7 = new Factory();
		f7.factoryCode = 3007;
		f7.factoryName = "Oceanic Plastics";
		f7.city = "Singapore";
		Machine m7 = new Machine();
		m7.machineType = "Injection Molder";
		m7.powerSource = "Hydraulic";
		m7.productionRate = 500;
		f7.machine = m7;
		f7.getFactoryDetails();

		Factory f8 = new Factory();
		f8.factoryCode = 3008;
		f8.factoryName = "Vertex Textiles";
		f8.city = "Dhaka";
		Machine m8 = new Machine();
		m8.machineType = "Power Loom";
		m8.powerSource = "Electric";
		m8.productionRate = 250;
		f8.machine = m8;
		f8.getFactoryDetails();

		Factory f9 = new Factory();
		f9.factoryCode = 3009;
		f9.factoryName = "Bio-Med Fab";
		f9.city = "Basel";
		Machine m9 = new Machine();
		m9.machineType = "3D Bio-Printer";
		m9.powerSource = "Electric";
		m9.productionRate = 5;
		f9.machine = m9;
		f9.getFactoryDetails();

		Factory f10 = new Factory();
		f10.factoryCode = 3010;
		f10.factoryName = "Northern Motors";
		f10.city = "Munich";
		Machine m10 = new Machine();
		m10.machineType = "Paint Sprayer";
		m10.powerSource = "Pneumatic";
		m10.productionRate = 25;
		f10.machine = m10;
		f10.getFactoryDetails();

		Factory f11 = new Factory();
		f11.factoryCode = 3011;
		f11.factoryName = "Solaris Energy";
		f11.city = "Phoenix";
		Machine m11 = new Machine();
		m11.machineType = "Panel Laminator";
		m11.powerSource = "Electric";
		m11.productionRate = 100;
		f11.machine = m11;
		f11.getFactoryDetails();

		Factory f12 = new Factory();
		f12.factoryCode = 3012;
		f12.factoryName = "Heavy Lift Co";
		f12.city = "Shanghai";
		Machine m12 = new Machine();
		m12.machineType = "Cargo Lift";
		m12.powerSource = "Hydraulic";
		m12.productionRate = 40;
		f12.machine = m12;
		f12.getFactoryDetails();

		Factory f13 = new Factory();
		f13.factoryCode = 3013;
		f13.factoryName = "Alpine Glass";
		f13.city = "Venice";
		Machine m13 = new Machine();
		m13.machineType = "Glass Blower";
		m13.powerSource = "Electric";
		m13.productionRate = 80;
		f13.machine = m13;
		f13.getFactoryDetails();

		Factory f14 = new Factory();
		f14.factoryCode = 3014;
		f14.factoryName = "Rapid Prototypes";
		f14.city = "Austin";
		Machine m14 = new Machine();
		m14.machineType = "Laser Cutter";
		m14.powerSource = "Electric";
		m14.productionRate = 150;
		f14.machine = m14;
		f14.getFactoryDetails();

		Factory f15 = new Factory();
		f15.factoryCode = 3015;
		f15.factoryName = "Emerald Mills";
		f15.city = "Dublin";
		Machine m15 = new Machine();
		m15.machineType = "Grain Miller";
		m15.powerSource = "Electric";
		m15.productionRate = 1000;
		f15.machine = m15;
		f15.getFactoryDetails();

		Factory f16 = new Factory();
		f16.factoryCode = 3016;
		f16.factoryName = "Cyber-Core";
		f16.city = "Seoul";
		Machine m16 = new Machine();
		m16.machineType = "SMT Machine";
		m16.powerSource = "Electric";
		m16.productionRate = 5000;
		f16.machine = m16;
		f16.getFactoryDetails();

		Factory f17 = new Factory();
		f17.factoryCode = 3017;
		f17.factoryName = "Deep Drill Ops";
		f17.city = "Oslo";
		Machine m17 = new Machine();
		m17.machineType = "Drill Rig";
		m17.powerSource = "Hydraulic";
		m17.productionRate = 10;
		f17.machine = m17;
		f17.getFactoryDetails();

		Factory f18 = new Factory();
		f18.factoryCode = 3018;
		f18.factoryName = "Cloud Aero";
		f18.city = "Seattle";
		Machine m18 = new Machine();
		m18.machineType = "Rivet Gun";
		m18.powerSource = "Pneumatic";
		m18.productionRate = 1200;
		f18.machine = m18;
		f18.getFactoryDetails();

		Factory f19 = new Factory();
		f19.factoryCode = 3019;
		f19.factoryName = "Pioneer Packaging";
		f19.city = "Melbourne";
		Machine m19 = new Machine();
		m19.machineType = "Vacuum Sealer";
		m19.powerSource = "Pneumatic";
		m19.productionRate = 600;
		f19.machine = m19;
		f19.getFactoryDetails();

		Factory f20 = new Factory();
		f20.factoryCode = 3020;
		f20.factoryName = "Grand Confectionery";
		f20.city = "Brussels";
		Machine m20 = new Machine();
		m20.machineType = "Chocolate Temperer";
		m20.powerSource = "Electric";
		m20.productionRate = 200;
		f20.machine = m20;
		f20.getFactoryDetails();
	}
}