public class CoffeeExecutor {
    public static void main(String[] args) {

        CCD c1 = new CCD();
        c1.outletId = 5001;
        c1.location = "Brigade Road";
        c1.providesWiFi = true;
        Coffee f1 = new Coffee();
        f1.blendName = "Cappuccino";
        f1.cupSize = "Regular";
        f1.price = 180.0;
        c1.coffee = f1;
        c1.getCCDDetails();

        CCD c2 = new CCD();
        c2.outletId = 5002;
        c2.location = "Indiranagar";
        c2.providesWiFi = true;
        Coffee f2 = new Coffee();
        f2.blendName = "Cafe Latte";
        f2.cupSize = "King";
        f2.price = 240.0;
        c2.coffee = f2;
        c2.getCCDDetails();

        CCD c3 = new CCD();
        c3.outletId = 5003;
        c3.location = "Koramangala";
        c3.providesWiFi = false;
        Coffee f3 = new Coffee();
        f3.blendName = "Espresso";
        f3.cupSize = "Small";
        f3.price = 120.0;
        c3.coffee = f3;
        c3.getCCDDetails();

        CCD c4 = new CCD();
        c4.outletId = 5004;
        c4.location = "Jayanagar";
        c4.providesWiFi = true;
        Coffee f4 = new Coffee();
        f4.blendName = "Iced Americano";
        f4.cupSize = "Regular";
        f4.price = 190.0;
        c4.coffee = f4;
        c4.getCCDDetails();

        CCD c5 = new CCD();
        c5.outletId = 5005;
        c5.location = "MG Road";
        c5.providesWiFi = true;
        Coffee f5 = new Coffee();
        f5.blendName = "Mocha";
        f5.cupSize = "King";
        f5.price = 260.0;
        c5.coffee = f5;
        c5.getCCDDetails();

        CCD c6 = new CCD();
        c6.outletId = 5006;
        c6.location = "Whitefield";
        c6.providesWiFi = true;
        Coffee f6 = new Coffee();
        f6.blendName = "Hazelnut Latte";
        f6.cupSize = "Regular";
        f6.price = 230.0;
        c6.coffee = f6;
        c6.getCCDDetails();

        CCD c7 = new CCD();
        c7.outletId = 5007;
        c7.location = "Malleshwaram";
        c7.providesWiFi = false;
        Coffee f7 = new Coffee();
        f7.blendName = "Filter Coffee";
        f7.cupSize = "Small";
        f7.price = 90.0;
        c7.coffee = f7;
        c7.getCCDDetails();

        CCD c8 = new CCD();
        c8.outletId = 5008;
        c8.location = "Electronic City";
        c8.providesWiFi = true;
        Coffee f8 = new Coffee();
        f8.blendName = "Caramel Macchiato";
        f8.cupSize = "King";
        f8.price = 280.0;
        c8.coffee = f8;
        c8.getCCDDetails();

        CCD c9 = new CCD();
        c9.outletId = 5009;
        c9.location = "HSR Layout";
        c9.providesWiFi = true;
        Coffee f9 = new Coffee();
        f9.blendName = "Flat White";
        f9.cupSize = "Regular";
        f9.price = 210.0;
        c9.coffee = f9;
        c9.getCCDDetails();

        CCD c10 = new CCD();
        c10.outletId = 5010;
        c10.location = "Bannerghatta";
        c10.providesWiFi = false;
        Coffee f10 = new Coffee();
        f10.blendName = "Irish Coffee";
        f10.cupSize = "Regular";
        f10.price = 250.0;
        c10.coffee = f10;
        c10.getCCDDetails();

        CCD c11 = new CCD();
        c11.outletId = 5011;
        c11.location = "Rajajinagar";
        c11.providesWiFi = true;
        Coffee f11 = new Coffee();
        f11.blendName = "Cold Sparkle";
        f11.cupSize = "Regular";
        f11.price = 170.0;
        c11.coffee = f11;
        c11.getCCDDetails();

        CCD c12 = new CCD();
        c12.outletId = 5012;
        c12.location = "Hebbal";
        c12.providesWiFi = true;
        Coffee f12 = new Coffee();
        f12.blendName = "Double Shot Espresso";
        f12.cupSize = "Small";
        f12.price = 150.0;
        c12.coffee = f12;
        c12.getCCDDetails();

        CCD c13 = new CCD();
        c13.outletId = 5013;
        c13.location = "Basavanagudi";
        c13.providesWiFi = false;
        Coffee f13 = new Coffee();
        f13.blendName = "Viennese Coffee";
        f13.cupSize = "Regular";
        f13.price = 220.0;
        c13.coffee = f13;
        c13.getCCDDetails();

        CCD c14 = new CCD();
        c14.outletId = 5014;
        c14.location = "Sadashivnagar";
        c14.providesWiFi = true;
        Coffee f14 = new Coffee();
        f14.blendName = "Affogato";
        f14.cupSize = "Small";
        f14.price = 200.0;
        c14.coffee = f14;
        c14.getCCDDetails();

        CCD c15 = new CCD();
        c15.outletId = 5015;
        c15.location = "Frazer Town";
        c15.providesWiFi = true;
        Coffee f15 = new Coffee();
        f15.blendName = "Cortado";
        f15.cupSize = "Small";
        f15.price = 160.0;
        c15.coffee = f15;
        c15.getCCDDetails();

        CCD c16 = new CCD();
        c16.outletId = 5016;
        c16.location = "Banaswadi";
        c16.providesWiFi = true;
        Coffee f16 = new Coffee();
        f16.blendName = "Macchiato";
        f16.cupSize = "Small";
        f16.price = 140.0;
        c16.coffee = f16;
        c16.getCCDDetails();

        CCD c17 = new CCD();
        c17.outletId = 5017;
        c17.location = "Kammanahalli";
        c17.providesWiFi = true;
        Coffee f17 = new Coffee();
        f17.blendName = "Turkish Coffee";
        f17.cupSize = "Small";
        f17.price = 180.0;
        c17.coffee = f17;
        c17.getCCDDetails();

        CCD c18 = new CCD();
        c18.outletId = 5018;
        c18.location = "RT Nagar";
        c18.providesWiFi = false;
        Coffee f18 = new Coffee();
        f18.blendName = "Frappe";
        f18.cupSize = "King";
        f18.price = 270.0;
        c18.coffee = f18;
        c18.getCCDDetails();

        CCD c19 = new CCD();
        c19.outletId = 5019;
        c19.location = "Ulsoor";
        c19.providesWiFi = true;
        Coffee f19 = new Coffee();
        f19.blendName = "Vanilla Latte";
        f19.cupSize = "Regular";
        f19.price = 230.0;
        c19.coffee = f19;
        c19.getCCDDetails();

        CCD c20 = new CCD();
        c20.outletId = 5020;
        c20.location = "Vasanth Nagar";
        c20.providesWiFi = true;
        Coffee f20 = new Coffee();
        f20.blendName = "Hot Chocolate";
        f20.cupSize = "King";
        f20.price = 250.0;
        c20.coffee = f20;
        c20.getCCDDetails();
    }
}