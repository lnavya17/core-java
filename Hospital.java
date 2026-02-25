class Hospital {
    public static void bookAppointment(String patientName, String symptom) {
        System.out.println("Appointment booked for " + patientName);
        System.out.println("Symptom registered: " + symptom);
        int bp = 120;
		boolean sugar = false;
        Nurse.basicCheck(patientName, symptom, bp, sugar);
    }
}