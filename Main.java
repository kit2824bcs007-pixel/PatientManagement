import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PatientDAO dao = new PatientDAO();

        while (true) {
            System.out.println("\n1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    Patient p = new Patient();

                    System.out.print("Name: ");
                    p.setName(sc.next());

                    System.out.print("Age: ");
                    p.setAge(sc.nextInt());

                    System.out.print("Gender: ");
                    p.setGender(sc.next());

                    System.out.print("Disease: ");
                    p.setDisease(sc.next());

                    System.out.print("Contact: ");
                    p.setContact(sc.next());

                    dao.addPatient(p);
                    break;

                case 2:
                    dao.viewPatients();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    System.out.print("New Disease: ");
                    String disease = sc.next();

                    dao.updatePatient(id, disease);
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    int delId = sc.nextInt();

                    dao.deletePatient(delId);
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}