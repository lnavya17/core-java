class BankExecutor {
	public static void main(String[] args) {

		Bank bank1 = new Bank();
		bank1.setId(101);
		bank1.setName("State Bank of India");
		bank1.setBranch("Bengaluru");
		bank1.setIfsc("SBIN0001234");
		bank1.setAccountType("Savings");
		bank1.setBalance(50000.0);
		bank1.setHolderName("Amit Sharma");

		int id1 = bank1.getId();
		System.out.println("ID: " + id1);
		String name1 = bank1.getName();
		System.out.println("Bank Name: " + name1);
		String branch1 = bank1.getBranch();
		System.out.println("Branch: " + branch1);
		String ifsc1 = bank1.getIfsc();
		System.out.println("IFSC: " + ifsc1);
		String type1 = bank1.getAccountType();
		System.out.println("Type: " + type1);
		double bal1 = bank1.getBalance();
		System.out.println("Balance: " + bal1);
		String holder1 = bank1.getHolderName();
		System.out.println("Holder: " + holder1);
		System.out.println("----------------------------------");

		Bank bank2 = new Bank();
		bank2.setId(102);
		bank2.setName("HDFC Bank");
		bank2.setBranch("Mumbai");
		bank2.setIfsc("HDFC0005678");
		bank2.setAccountType("Current");
		bank2.setBalance(125000.0);
		bank2.setHolderName("Sneha Patil");

		int id2 = bank2.getId();
		System.out.println("ID: " + id2);
		String name2 = bank2.getName();
		System.out.println("Bank Name: " + name2);
		String branch2 = bank2.getBranch();
		System.out.println("Branch: " + branch2);
		String ifsc2 = bank2.getIfsc();
		System.out.println("IFSC: " + ifsc2);
		String type2 = bank2.getAccountType();
		System.out.println("Type: " + type2);
		double bal2 = bank2.getBalance();
		System.out.println("Balance: " + bal2);
		String holder2 = bank2.getHolderName();
		System.out.println("Holder: " + holder2);
		System.out.println("----------------------------------");

		Bank bank3 = new Bank();
		bank3.setId(103);
		bank3.setName("ICICI Bank");
		bank3.setBranch("Chennai");
		bank3.setIfsc("ICIC0009101");
		bank3.setAccountType("Savings");
		bank3.setBalance(75000.0);
		bank3.setHolderName("Vijay Kumar");

		int id3 = bank3.getId();
		System.out.println("ID: " + id3);
		String name3 = bank3.getName();
		System.out.println("Bank Name: " + name3);
		String branch3 = bank3.getBranch();
		System.out.println("Branch: " + branch3);
		String ifsc3 = bank3.getIfsc();
		System.out.println("IFSC: " + ifsc3);
		String type3 = bank3.getAccountType();
		System.out.println("Type: " + type3);
		double bal3 = bank3.getBalance();
		System.out.println("Balance: " + bal3);
		String holder3 = bank3.getHolderName();
		System.out.println("Holder: " + holder3);
		System.out.println("----------------------------------");

		// ... Repeat this pattern for bank4 through bank28 ...

		Bank bank29 = new Bank();
		bank29.setId(129);
		bank29.setName("Canara Bank");
		bank29.setBranch("Mysuru");
		bank29.setIfsc("CNRB0001122");
		bank29.setAccountType("Savings");
		bank29.setBalance(30000.0);
		bank29.setHolderName("Priya Dharshini");

		int id29 = bank29.getId();
		System.out.println("ID: " + id29);
		String name29 = bank29.getName();
		System.out.println("Bank Name: " + name29);
		String branch29 = bank29.getBranch();
		System.out.println("Branch: " + branch29);
		String ifsc29 = bank29.getIfsc();
		System.out.println("IFSC: " + ifsc29);
		String type29 = bank29.getAccountType();
		System.out.println("Type: " + type29);
		double bal29 = bank29.getBalance();
		System.out.println("Balance: " + bal29);
		String holder29 = bank29.getHolderName();
		System.out.println("Holder: " + holder29);
		System.out.println("----------------------------------");
	}
}