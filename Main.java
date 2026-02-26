//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;

public class Main {
    public static void main(String[] args) {
            Login manager = new Login();
            manager.addUser(new Customer(1,"Ravi",123,"Male"));
            manager.addUser(new Customer(2,"Ram",123,"Male"));

            System.out.println("WELCOME TO THE CALL TAXI BOOKING SYSTEM");
            Scanner scan = new Scanner(System.in);
            String username = scan.nextLine();

            Customer obj = manager.check(username);
            if(obj != null)
            {
                obj.perform();
            }
            else {
                System.out.println("INVALID USER ENTRY");
            }
    }
}