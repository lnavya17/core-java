public class Formula1Executor {
    public static void main(String[] args) {

        Franchise fr1 = new Franchise("Dietrich Mateschitz",145,"Honda RBPT");
		Formula1 f1 = new Formula1(1,"Red Bull Racing","Max Verstappen",fr1);
		f1.getFormula1Details();
		System.out.println("-------------------------");

		Franchise fr2 = new Franchise("Toto Wolff",145,"Mercedes");
		Formula1 f2 = new Formula1(44,"Mercedes-AMG","Lewis Hamilton",fr2);
		f2.getFormula1Details();
		System.out.println("-------------------------");

		Franchise fr3 = new Franchise("John Elkann",145,"Ferrari");
		Formula1 f3 = new Formula1(16,"Scuderia Ferrari","Charles Leclerc",fr3);
		f3.getFormula1Details();
		System.out.println("-------------------------");

		Franchise fr4 = new Franchise("Zak Brown",140,"Mercedes");
		Formula1 f4 = new Formula1(4,"McLaren","Lando Norris",fr4);
		f4.getFormula1Details();
		System.out.println("-------------------------");

		Franchise fr5 = new Franchise("Lawrence Stroll",142,"Mercedes");
		Formula1 f5 = new Formula1(14,"Aston Martin","Fernando Alonso",fr5);
		f5.getFormula1Details();
		System.out.println("-------------------------");

		Franchise fr6 = new Franchise("Renault Group",138,"Renault");
		Formula1 f6 = new Formula1(10,"Alpine","Pierre Gasly",fr6);
		f6.getFormula1Details();
		System.out.println("-------------------------");

		Franchise fr7 = new Franchise("Dorilton Capital",135,"Mercedes");
		Formula1 f7 = new Formula1(23,"Williams","Alex Albon",fr7);
		f7.getFormula1Details();
		System.out.println("-------------------------");

		Franchise fr8 = new Franchise("Red Bull GmbH",130,"Honda RBPT");
		Formula1 f8 = new Formula1(22,"Visa Cash App RB","Yuki Tsunoda",fr8);
		f8.getFormula1Details();
		System.out.println("-------------------------");

		Franchise fr9 = new Franchise("Gene Haas",125,"Ferrari");
		Formula1 f9 = new Formula1(27,"Haas","Nico Hulkenberg",fr9);
		f9.getFormula1Details();
		System.out.println("-------------------------");

		Franchise fr10 = new Franchise("Audi AG",132,"Ferrari");
		Formula1 f10 = new Formula1(77,"Kick Sauber","Valtteri Bottas",fr10);
		f10.getFormula1Details();
		System.out.println("-------------------------");

		Franchise fr11 = new Franchise("Christian Horner",145,"Honda RBPT");
		Formula1 f11 = new Formula1(11,"Red Bull Racing B","Sergio Perez",fr11);
		f11.getFormula1Details();
		System.out.println("-------------------------");

		Franchise fr12 = new Franchise("Ineos",145,"Mercedes");
		Formula1 f12 = new Formula1(63,"Mercedes B","George Russell",fr12);
		f12.getFormula1Details();
		System.out.println("-------------------------");

		Franchise fr13 = new Franchise("Piero Ferrari",145,"Ferrari");
		Formula1 f13 = new Formula1(55,"Ferrari B","Carlos Sainz",fr13);
		f13.getFormula1Details();
		System.out.println("-------------------------");

		Franchise fr14 = new Franchise("Mansour Ojjeh",140,"Mercedes");
		Formula1 f14 = new Formula1(81,"McLaren B","Oscar Piastri",fr14);
		f14.getFormula1Details();
		System.out.println("-------------------------");

		Franchise fr15 = new Franchise("Stroll Sr.",142,"Mercedes");
		Formula1 f15 = new Formula1(18,"Aston Martin B","Lance Stroll",fr15);
		f15.getFormula1Details();
		System.out.println("-------------------------");

		Franchise fr16 = new Franchise("Luca de Meo",138,"Renault");
		Formula1 f16 = new Formula1(31,"Alpine B","Esteban Ocon",fr16);
		f16.getFormula1Details();
		System.out.println("-------------------------");

		Franchise fr17 = new Franchise("James Vowles",135,"Mercedes");
		Formula1 f17 = new Formula1(2,"Williams B","Logan Sargeant",fr17);
		f17.getFormula1Details();
		System.out.println("-------------------------");

		Franchise fr18 = new Franchise("Laurent Mekies",130,"Honda RBPT");
		Formula1 f18 = new Formula1(3,"RB B","Daniel Ricciardo",fr18);
		f18.getFormula1Details();
		System.out.println("-------------------------");

		Franchise fr19 = new Franchise("Ayao Komatsu",125,"Ferrari");
		Formula1 f19 = new Formula1(20,"Haas B","Kevin Magnussen",fr19);
		f19.getFormula1Details();
		System.out.println("-------------------------");

		Franchise fr20 = new Franchise("Alessandro Bravi",132,"Ferrari");
		Formula1 f20 = new Formula1(24,"Sauber B","Zhou Guanyu",fr20);
		f20.getFormula1Details();
		System.out.println("-------------------------");
    }
}