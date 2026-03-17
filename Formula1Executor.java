public class Formula1Executor {
    public static void main(String[] args) {

        Formula1 f1 = new Formula1();
        f1.carNumber = 1;
        f1.teamName = "Red Bull Racing";
        f1.leadDriver = "Max Verstappen";
        Franchise fr1 = new Franchise();
        fr1.ownerName = "Dietrich Mateschitz";
        fr1.budgetInMillions = 145;
        fr1.engineSupplier = "Honda RBPT";
        f1.franchise = fr1;
        f1.getFormula1Details();

        Formula1 f2 = new Formula1();
        f2.carNumber = 44;
        f2.teamName = "Mercedes-AMG";
        f2.leadDriver = "Lewis Hamilton";
        Franchise fr2 = new Franchise();
        fr2.ownerName = "Toto Wolff";
        fr2.budgetInMillions = 145;
        fr2.engineSupplier = "Mercedes";
        f2.franchise = fr2;
        f2.getFormula1Details();

        Formula1 f3 = new Formula1();
        f3.carNumber = 16;
        f3.teamName = "Scuderia Ferrari";
        f3.leadDriver = "Charles Leclerc";
        Franchise fr3 = new Franchise();
        fr3.ownerName = "John Elkann";
        fr3.budgetInMillions = 145;
        fr3.engineSupplier = "Ferrari";
        f3.franchise = fr3;
        f3.getFormula1Details();

        Formula1 f4 = new Formula1();
        f4.carNumber = 4;
        f4.teamName = "McLaren";
        f4.leadDriver = "Lando Norris";
        Franchise fr4 = new Franchise();
        fr4.ownerName = "Zak Brown";
        fr4.budgetInMillions = 140;
        fr4.engineSupplier = "Mercedes";
        f4.franchise = fr4;
        f4.getFormula1Details();

        Formula1 f5 = new Formula1();
        f5.carNumber = 14;
        f5.teamName = "Aston Martin";
        f5.leadDriver = "Fernando Alonso";
        Franchise fr5 = new Franchise();
        fr5.ownerName = "Lawrence Stroll";
        fr5.budgetInMillions = 142;
        fr5.engineSupplier = "Mercedes";
        f5.franchise = fr5;
        f5.getFormula1Details();

        Formula1 f6 = new Formula1();
        f6.carNumber = 10;
        f6.teamName = "Alpine";
        f6.leadDriver = "Pierre Gasly";
        Franchise fr6 = new Franchise();
        fr6.ownerName = "Renault Group";
        fr6.budgetInMillions = 138;
        fr6.engineSupplier = "Renault";
        f6.franchise = fr6;
        f6.getFormula1Details();

        Formula1 f7 = new Formula1();
        f7.carNumber = 23;
        f7.teamName = "Williams";
        f7.leadDriver = "Alex Albon";
        Franchise fr7 = new Franchise();
        fr7.ownerName = "Dorilton Capital";
        fr7.budgetInMillions = 135;
        fr7.engineSupplier = "Mercedes";
        f7.franchise = fr7;
        f7.getFormula1Details();

        Formula1 f8 = new Formula1();
        f8.carNumber = 22;
        f8.teamName = "Visa Cash App RB";
        f8.leadDriver = "Yuki Tsunoda";
        Franchise fr8 = new Franchise();
        fr8.ownerName = "Red Bull GmbH";
        fr8.budgetInMillions = 130;
        fr8.engineSupplier = "Honda RBPT";
        f8.franchise = fr8;
        f8.getFormula1Details();

        Formula1 f9 = new Formula1();
        f9.carNumber = 27;
        f9.teamName = "Haas";
        f9.leadDriver = "Nico Hulkenberg";
        Franchise fr9 = new Franchise();
        fr9.ownerName = "Gene Haas";
        fr9.budgetInMillions = 125;
        fr9.engineSupplier = "Ferrari";
        f9.franchise = fr9;
        f9.getFormula1Details();

        Formula1 f10 = new Formula1();
        f10.carNumber = 77;
        f10.teamName = "Kick Sauber";
        f10.leadDriver = "Valtteri Bottas";
        Franchise fr10 = new Franchise();
        fr10.ownerName = "Audi AG";
        fr10.budgetInMillions = 132;
        fr10.engineSupplier = "Ferrari";
        f10.franchise = fr10;
        f10.getFormula1Details();

        Formula1 f11 = new Formula1();
        f11.carNumber = 11;
        f11.teamName = "Red Bull Racing B";
        f11.leadDriver = "Sergio Perez";
        Franchise fr11 = new Franchise();
        fr11.ownerName = "Christian Horner";
        fr11.budgetInMillions = 145;
        fr11.engineSupplier = "Honda RBPT";
        f11.franchise = fr11;
        f11.getFormula1Details();

        Formula1 f12 = new Formula1();
        f12.carNumber = 63;
        f12.teamName = "Mercedes B";
        f12.leadDriver = "George Russell";
        Franchise fr12 = new Franchise();
        fr12.ownerName = "Ineos";
        fr12.budgetInMillions = 145;
        fr12.engineSupplier = "Mercedes";
        f12.franchise = fr12;
        f12.getFormula1Details();

        Formula1 f13 = new Formula1();
        f13.carNumber = 55;
        f13.teamName = "Ferrari B";
        f13.leadDriver = "Carlos Sainz";
        Franchise fr13 = new Franchise();
        fr13.ownerName = "Piero Ferrari";
        fr13.budgetInMillions = 145;
        fr13.engineSupplier = "Ferrari";
        f13.franchise = fr13;
        f13.getFormula1Details();

        Formula1 f14 = new Formula1();
        f14.carNumber = 81;
        f14.teamName = "McLaren B";
        f14.leadDriver = "Oscar Piastri";
        Franchise fr14 = new Franchise();
        fr14.ownerName = "Mansour Ojjeh";
        fr14.budgetInMillions = 140;
        fr14.engineSupplier = "Mercedes";
        f14.franchise = fr14;
        f14.getFormula1Details();

        Formula1 f15 = new Formula1();
        f15.carNumber = 18;
        f15.teamName = "Aston Martin B";
        f15.leadDriver = "Lance Stroll";
        Franchise fr15 = new Franchise();
        fr15.ownerName = "Stroll Sr.";
        fr15.budgetInMillions = 142;
        fr15.engineSupplier = "Mercedes";
        f15.franchise = fr15;
        f15.getFormula1Details();

        Formula1 f16 = new Formula1();
        f16.carNumber = 31;
        f16.teamName = "Alpine B";
        f16.leadDriver = "Esteban Ocon";
        Franchise fr16 = new Franchise();
        fr16.ownerName = "Luca de Meo";
        fr16.budgetInMillions = 138;
        fr16.engineSupplier = "Renault";
        f16.franchise = fr16;
        f16.getFormula1Details();

        Formula1 f17 = new Formula1();
        f17.carNumber = 2;
        f17.teamName = "Williams B";
        f17.leadDriver = "Logan Sargeant";
        Franchise fr17 = new Franchise();
        fr17.ownerName = "James Vowles";
        fr17.budgetInMillions = 135;
        fr17.engineSupplier = "Mercedes";
        f17.franchise = fr17;
        f17.getFormula1Details();

        Formula1 f18 = new Formula1();
        f18.carNumber = 3;
        f18.teamName = "RB B";
        f18.leadDriver = "Daniel Ricciardo";
        Franchise fr18 = new Franchise();
        fr18.ownerName = "Laurent Mekies";
        fr18.budgetInMillions = 130;
        fr18.engineSupplier = "Honda RBPT";
        f18.franchise = fr18;
        f18.getFormula1Details();

        Formula1 f19 = new Formula1();
        f19.carNumber = 20;
        f19.teamName = "Haas B";
        f19.leadDriver = "Kevin Magnussen";
        Franchise fr19 = new Franchise();
        fr19.ownerName = "Ayao Komatsu";
        fr19.budgetInMillions = 125;
        fr19.engineSupplier = "Ferrari";
        f19.franchise = fr19;
        f19.getFormula1Details();

        Formula1 f20 = new Formula1();
        f20.carNumber = 24;
        f20.teamName = "Sauber B";
        f20.leadDriver = "Zhou Guanyu";
        Franchise fr20 = new Franchise();
        fr20.ownerName = "Alessandro Bravi";
        fr20.budgetInMillions = 132;
        fr20.engineSupplier = "Ferrari";
        f20.franchise = fr20;
        f20.getFormula1Details();
    }
}