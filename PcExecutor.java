public class PcExecutor {
    public static void main(String[] args) {

        Pc p1 = new Pc();
        p1.pcSerialNumber = 1001;
        p1.pcModel = "Alienware Aurora";
        p1.cabinetType = "Full Tower";
        Hardware h1 = new Hardware();
        h1.componentName = "Graphics Card";
        h1.brand = "NVIDIA";
        h1.specification = "RTX 4090 24GB";
        p1.hardware = h1;
        p1.getPcDetails();

        Pc p2 = new Pc();
        p2.pcSerialNumber = 1002;
        p2.pcModel = "HP Omen 45L";
        p2.cabinetType = "Mid Tower";
        Hardware h2 = new Hardware();
        h2.componentName = "Processor";
        h2.brand = "Intel";
        h2.specification = "Core i9-14900K";
        p2.hardware = h2;
        p2.getPcDetails();

        Pc p3 = new Pc();
        p3.pcSerialNumber = 1003;
        p3.pcModel = "ASUS ROG Strix";
        p3.cabinetType = "Mini-ITX";
        Hardware h3 = new Hardware();
        h3.componentName = "RAM";
        h3.brand = "Corsair";
        h3.specification = "64GB DDR5 6000MHz";
        p3.hardware = h3;
        p3.getPcDetails();

        Pc p4 = new Pc();
        p4.pcSerialNumber = 1004;
        p4.pcModel = "MSI Aegis RS";
        p4.cabinetType = "Mid Tower";
        Hardware h4 = new Hardware();
        h4.componentName = "Storage";
        h4.brand = "Samsung";
        h4.specification = "2TB NVMe Gen5 SSD";
        p4.hardware = h4;
        p4.getPcDetails();

        Pc p5 = new Pc();
        p5.pcSerialNumber = 1005;
        p5.pcModel = "Lenovo Legion T7";
        p5.cabinetType = "Full Tower";
        Hardware h5 = new Hardware();
        h5.componentName = "Motherboard";
        h5.brand = "ASUS";
        h5.specification = "Z790 Maximus Hero";
        p5.hardware = h5;
        p5.getPcDetails();

        Pc p6 = new Pc();
        p6.pcSerialNumber = 1006;
        p6.pcModel = "Corsair One i500";
        p6.cabinetType = "Small Form Factor";
        Hardware h6 = new Hardware();
        h6.componentName = "Liquid Cooler";
        h6.brand = "NZXT";
        h6.specification = "Kraken Elite 360";
        p6.hardware = h6;
        p6.getPcDetails();

        Pc p7 = new Pc();
        p7.pcSerialNumber = 1007;
        p7.pcModel = "Acer Predator Orion";
        p7.cabinetType = "Full Tower";
        Hardware h7 = new Hardware();
        h7.componentName = "Power Supply";
        h7.brand = "EVGA";
        h7.specification = "1000W 80+ Gold";
        p7.hardware = h7;
        p7.getPcDetails();

        Pc p8 = new Pc();
        p8.pcSerialNumber = 1008;
        p8.pcModel = "Razer Tomahawk";
        p8.cabinetType = "Mid Tower";
        Hardware h8 = new Hardware();
        h8.componentName = "Graphics Card";
        h8.brand = "AMD";
        h8.specification = "Radeon RX 7900 XTX";
        p8.hardware = h8;
        p8.getPcDetails();

        Pc p9 = new Pc();
        p9.pcSerialNumber = 1009;
        p9.pcModel = "Digital Storm Velox";
        p9.cabinetType = "Open Frame";
        Hardware h9 = new Hardware();
        h9.componentName = "Processor";
        h9.brand = "AMD";
        h9.specification = "Ryzen 9 7950X3D";
        p9.hardware = h9;
        p9.getPcDetails();

        Pc p10 = new Pc();
        p10.pcSerialNumber = 1010;
        p10.pcModel = "Falcon Northwest";
        p10.cabinetType = "Custom Wood Panel";
        Hardware h10 = new Hardware();
        h10.componentName = "Sound Card";
        h10.brand = "Creative";
        h10.specification = "Sound Blaster AE-9";
        p10.hardware = h10;
        p10.getPcDetails();

        Pc p11 = new Pc();
        p11.pcSerialNumber = 1011;
        p11.pcModel = "CyberPowerPC Luxe";
        p11.cabinetType = "Mid Tower";
        Hardware h11 = new Hardware();
        h11.componentName = "Case Fans";
        h11.brand = "Lian Li";
        h11.specification = "Uni Fan SL-Infinity";
        p11.hardware = h11;
        p11.getPcDetails();

        Pc p12 = new Pc();
        p12.pcSerialNumber = 1012;
        p12.pcModel = "NZXT Player: Three";
        p12.cabinetType = "H9 Flow Case";
        Hardware h12 = new Hardware();
        h12.componentName = "RAM";
        h12.brand = "G.Skill";
        h12.specification = "32GB Trident Z5";
        p12.hardware = h12;
        p12.getPcDetails();

        Pc p13 = new Pc();
        p13.pcSerialNumber = 1013;
        p13.pcModel = "Skytech Prism II";
        p13.cabinetType = "Tempered Glass";
        Hardware h13 = new Hardware();
        h13.componentName = "SSD";
        h13.brand = "Crucial";
        h13.specification = "4TB T700 Gen5";
        p13.hardware = h13;
        p13.getPcDetails();

        Pc p14 = new Pc();
        p14.pcSerialNumber = 1014;
        p14.pcModel = "Origin PC Millennium";
        p14.cabinetType = "Super Tower";
        Hardware h14 = new Hardware();
        h14.componentName = "Network Card";
        h14.brand = "TP-Link";
        h14.specification = "Wi-Fi 7 PCIe Adapter";
        p14.hardware = h14;
        p14.getPcDetails();

        Pc p15 = new Pc();
        p15.pcSerialNumber = 1015;
        p15.pcModel = "Zotac MEK Hero";
        p15.cabinetType = "Compact Mid Tower";
        Hardware h15 = new Hardware();
        h15.componentName = "Graphics Card";
        h15.brand = "Zotac";
        h15.specification = "RTX 4070 Ti";
        p15.hardware = h15;
        p15.getPcDetails();

        Pc p16 = new Pc();
        p16.pcSerialNumber = 1016;
        p16.pcModel = "Maingear Vybe";
        p16.cabinetType = "Mid Tower";
        Hardware h16 = new Hardware();
        h16.componentName = "Motherboard";
        h16.brand = "Gigabyte";
        h16.specification = "X670E Aorus Master";
        p16.hardware = h16;
        p16.getPcDetails();

        Pc p17 = new Pc();
        p17.pcSerialNumber = 1017;
        p17.pcModel = "CLX Scarab";
        p17.cabinetType = "Mini Tower";
        Hardware h17 = new Hardware();
        h17.componentName = "Processor";
        h17.brand = "Intel";
        h17.specification = "Core i7-13700K";
        p17.hardware = h17;
        p17.getPcDetails();

        Pc p18 = new Pc();
        p18.pcSerialNumber = 1018;
        p18.pcModel = "iBuyPower Y60";
        p18.cabinetType = "Panoramic View";
        Hardware h18 = new Hardware();
        h18.componentName = "PSU";
        h18.brand = "Seasonic";
        h18.specification = "Vertex GX-1200";
        p18.hardware = h18;
        p18.getPcDetails();

        Pc p19 = new Pc();
        p19.pcSerialNumber = 1019;
        p19.pcModel = "Be Quiet! Dark Base";
        p19.cabinetType = "Silent Case";
        Hardware h19 = new Hardware();
        h19.componentName = "Thermal Paste";
        h19.brand = "Thermal Grizzly";
        h19.specification = "Kryonaut Extreme";
        p19.hardware = h19;
        p19.getPcDetails();

        Pc p20 = new Pc();
        p20.pcSerialNumber = 1020;
        p20.pcModel = "Thermaltake Tower 500";
        p20.cabinetType = "Vertical Tower";
        Hardware h20 = new Hardware();
        h20.componentName = "Capture Card";
        h20.brand = "Elgato";
        h20.specification = "4K60 Pro";
        p20.hardware = h20;
        p20.getPcDetails();
    }
}