import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class PatientRecord<T1, T2> {
    private T1 patientID;
    private T2 doctorAssigned;

    public void addRecord(T1 patientID, T2 doctorAssigned) {
        this.patientID = patientID;
        this.doctorAssigned = doctorAssigned;
    }

    public void displayRecord() {
        System.out.println("Patient ID: " + patientID + " | Doctor Assigned: " + doctorAssigned);
    }
}

public class HospitalSystem {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        PatientRecord<String, String> alphanumericRecord = new PatientRecord<>();
        System.out.println("--- Enter Details for Alphanumeric Patient Record ---");
        System.out.print("Enter Alphanumeric Patient ID (e.g., P101A): ");
        String alphaId = reader.readLine();
        System.out.print("Enter Assigned Doctor Name: ");
        String doctor1 = reader.readLine();
        
        alphanumericRecord.addRecord(alphaId, doctor1);

        PatientRecord<String, String> numericStringRecord = new PatientRecord<>();
        System.out.println("\n--- Enter Details for Numeric Patient Record ---");
        System.out.print("Enter Numeric Patient ID (e.g., 10245): ");
        String numId = reader.readLine();
        System.out.print("Enter Assigned Doctor Name: ");
        String doctor2 = reader.readLine();
        
        numericStringRecord.addRecord(numId, doctor2);

        System.out.println("\n=== Stored Hospital Patient Records ===");
        alphanumericRecord.displayRecord();
        numericStringRecord.displayRecord();
          System.out.println("ANANYA");
        System.out.println("1WA25CS033");

    }
}
