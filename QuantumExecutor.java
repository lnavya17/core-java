public class QuantumExecutor {
    public static void main(String[] args) {
       
        QuantumProcessor q1 = new QuantumProcessor(1001);
        QuantumProcessor q2 = new QuantumProcessor("Gate-Model");
        QuantumProcessor q3 = new QuantumProcessor(0.0015);
        QuantumProcessor q4 = new QuantumProcessor(54, "Dilution Refrigerator");
        QuantumProcessor q5 = new QuantumProcessor(0.015, "TSMC Quantum Lab", 250);
        QuantumProcessor q6 = new QuantumProcessor(100.5, 5);
        QuantumProcessor q7 = new QuantumProcessor("Silicon-Carbide", true);
    }
}