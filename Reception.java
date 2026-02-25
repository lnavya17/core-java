class Reception {
    public static void book(String patientName, String symptom, String email, long mobile) {
        System.out.println("Reception received booking request");
        System.out.println("Patient Name is: " + patientName);
        System.out.println("EmailID of Patient : " + email);
        System.out.println("Mobile Number of patient: " + mobile);
        
        Hospital.bookAppointment(patientName, symptom);
    }
}
