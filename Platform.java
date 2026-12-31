import java.util.*;

public class Platform {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int option = -1;
        while (option != 0) {
            System.out.println("\n---------- RAILWAY RESERVATION SYSTEM ----------");
            System.out.println("1. Admin\n2. Staff\n3. Student\n0. Exit");
            System.out.print("Select User: ");
            option = sc.nextInt();
            switch (option) {
                // case 1: Admin.dashboard(sc); break;
                // case 2: Staff.dashboard(sc); break;
                // case 3: Student.dashboard(sc); break;
                case 0: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid Option");
            }
        }
        sc.close();
    }
}
