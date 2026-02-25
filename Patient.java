class Patient {
    public static void sick() {
		System.out.println("In patient class sick method is invoked!!!");
        System.out.println("Patient is feeling sick.");
        
        String name= "Navya"; 
		String symptom = "Fever";
		String email="lnavya30@gmail.com";
		long mobileNo= 9876543210L;
        Mobile.register(name, symptom, email,mobileNo);
    }
}
