import java.util.*;

public class Main {

    // Patient Class (inside Main)
    static class Patient {
        int id;
        String name;
        int age;
        String disease;

        Patient next; // LinkedList pointer

        Patient(int id, String name, int age, String disease) {
            this.id = id;
            this.name = name;
            this.age = age;
            this.disease = disease;
            this.next = null;
        }
    }

    // LinkedList head
    static Patient head = null;

    // Queue and Stack
    static Queue<Patient> queue = new LinkedList<>();
    static Stack<Patient> recent = new Stack<>();

    static Scanner sc = new Scanner(System.in);

    // Add Patient
    static void addPatient() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        Patient newPatient = new Patient(id, name, age, disease);

        if (head == null) {
            head = newPatient;
        } else {
            Patient temp = head;
            while (temp.next != null)
                temp = temp.next;
            temp.next = newPatient;
        }

        System.out.println("Patient Added\n");
    }

    // Display Patients
    static void displayPatients() {
        if (head == null) {
            System.out.println("No Records\n");
            return;
        }

        Patient temp = head;
        while (temp != null) {
            System.out.println(temp.id + " | " + temp.name + " | " + temp.age + " | " + temp.disease);
            temp = temp.next;
        }
        System.out.println();
    }

    // Search Patient
    static void searchPatient() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        Patient temp = head;
        while (temp != null) {
            if (temp.id == id) {
                System.out.println("Found: " + temp.name + " | " + temp.age + " | " + temp.disease + "\n");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Not Found\n");
    }

    // Add to Queue
    static void addToQueue() {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        Patient temp = head;
        while (temp != null) {
            if (temp.id == id) {
                queue.add(temp);
                System.out.println("Added to Queue\n");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Patient Not Found\n");
    }

    // Treat Patient
    static void treatPatient() {
        if (queue.isEmpty()) {
            System.out.println("Queue Empty\n");
            return;
        }

        Patient p = queue.poll();
        System.out.println("Treating: " + p.name);

        recent.push(p);
    }

    // Show Recent Patients
    static void showRecent() {
        if (recent.isEmpty()) {
            System.out.println("No Recent Patients\n");
            return;
        }

        System.out.println("Recent Patients:");
        for (int i = recent.size() - 1; i >= 0; i--) {
            Patient p = recent.get(i);
            System.out.println(p.id + " | " + p.name);
        }
        System.out.println();
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("===== HOSPITAL SYSTEM =====");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Add to Queue");
            System.out.println("5. Treat Patient");
            System.out.println("6. View Recent");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1: addPatient(); break;
                case 2: displayPatients(); break;
                case 3: searchPatient(); break;
                case 4: addToQueue(); break;
                case 5: treatPatient(); break;
                case 6: showRecent(); break;
                case 7: System.exit(0);
                default: System.out.println("Invalid Choice\n");
            }
        }
    }
}
