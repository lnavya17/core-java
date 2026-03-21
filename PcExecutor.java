public class PcExecutor {
    public static void main(String[] args) {

        Hardware h1 = new Hardware("Graphics Card","NVIDIA","RTX 4090 24GB");
		Pc p1 = new Pc(1001,"Alienware Aurora","Full Tower",h1);
		p1.getPcDetails();
		System.out.println("-------------------------");

		Hardware h2 = new Hardware("Processor","Intel","Core i9-14900K");
		Pc p2 = new Pc(1002,"HP Omen 45L","Mid Tower",h2);
		p2.getPcDetails();
		System.out.println("-------------------------");

		Hardware h3 = new Hardware("RAM","Corsair","64GB DDR5 6000MHz");
		Pc p3 = new Pc(1003,"ASUS ROG Strix","Mini-ITX",h3);
		p3.getPcDetails();
		System.out.println("-------------------------");

		Hardware h4 = new Hardware("Storage","Samsung","2TB NVMe Gen5 SSD");
		Pc p4 = new Pc(1004,"MSI Aegis RS","Mid Tower",h4);
		p4.getPcDetails();
		System.out.println("-------------------------");

		Hardware h5 = new Hardware("Motherboard","ASUS","Z790 Maximus Hero");
		Pc p5 = new Pc(1005,"Lenovo Legion T7","Full Tower",h5);
		p5.getPcDetails();
		System.out.println("-------------------------");

		Hardware h6 = new Hardware("Liquid Cooler","NZXT","Kraken Elite 360");
		Pc p6 = new Pc(1006,"Corsair One i500","Small Form Factor",h6);
		p6.getPcDetails();
		System.out.println("-------------------------");

		Hardware h7 = new Hardware("Power Supply","EVGA","1000W 80+ Gold");
		Pc p7 = new Pc(1007,"Acer Predator Orion","Full Tower",h7);
		p7.getPcDetails();
		System.out.println("-------------------------");

		Hardware h8 = new Hardware("Graphics Card","AMD","Radeon RX 7900 XTX");
		Pc p8 = new Pc(1008,"Razer Tomahawk","Mid Tower",h8);
		p8.getPcDetails();
		System.out.println("-------------------------");

		Hardware h9 = new Hardware("Processor","AMD","Ryzen 9 7950X3D");
		Pc p9 = new Pc(1009,"Digital Storm Velox","Open Frame",h9);
		p9.getPcDetails();
		System.out.println("-------------------------");

		Hardware h10 = new Hardware("Sound Card","Creative","Sound Blaster AE-9");
		Pc p10 = new Pc(1010,"Falcon Northwest","Custom Wood Panel",h10);
		p10.getPcDetails();
		System.out.println("-------------------------");

		Hardware h11 = new Hardware("Case Fans","Lian Li","Uni Fan SL-Infinity");
		Pc p11 = new Pc(1011,"CyberPowerPC Luxe","Mid Tower",h11);
		p11.getPcDetails();
		System.out.println("-------------------------");

		Hardware h12 = new Hardware("RAM","G.Skill","32GB Trident Z5");
		Pc p12 = new Pc(1012,"NZXT Player: Three","H9 Flow Case",h12);
		p12.getPcDetails();
		System.out.println("-------------------------");

		Hardware h13 = new Hardware("SSD","Crucial","4TB T700 Gen5");
		Pc p13 = new Pc(1013,"Skytech Prism II","Tempered Glass",h13);
		p13.getPcDetails();
		System.out.println("-------------------------");

		Hardware h14 = new Hardware("Network Card","TP-Link","Wi-Fi 7 PCIe Adapter");
		Pc p14 = new Pc(1014,"Origin PC Millennium","Super Tower",h14);
		p14.getPcDetails();
		System.out.println("-------------------------");

		Hardware h15 = new Hardware("Graphics Card","Zotac","RTX 4070 Ti");
		Pc p15 = new Pc(1015,"Zotac MEK Hero","Compact Mid Tower",h15);
		p15.getPcDetails();
		System.out.println("-------------------------");

		Hardware h16 = new Hardware("Motherboard","Gigabyte","X670E Aorus Master");
		Pc p16 = new Pc(1016,"Maingear Vybe","Mid Tower",h16);
		p16.getPcDetails();
		System.out.println("-------------------------");

		Hardware h17 = new Hardware("Processor","Intel","Core i7-13700K");
		Pc p17 = new Pc(1017,"CLX Scarab","Mini Tower",h17);
		p17.getPcDetails();
		System.out.println("-------------------------");

		Hardware h18 = new Hardware("PSU","Seasonic","Vertex GX-1200");
		Pc p18 = new Pc(1018,"iBuyPower Y60","Panoramic View",h18);
		p18.getPcDetails();
		System.out.println("-------------------------");

		Hardware h19 = new Hardware("Thermal Paste","Thermal Grizzly","Kryonaut Extreme");
		Pc p19 = new Pc(1019,"Be Quiet! Dark Base","Silent Case",h19);
		p19.getPcDetails();
		System.out.println("-------------------------");

		Hardware h20 = new Hardware("Capture Card","Elgato","4K60 Pro");
		Pc p20 = new Pc(1020,"Thermaltake Tower 500","Vertical Tower",h20);
		p20.getPcDetails();
		System.out.println("-------------------------");
    }
}