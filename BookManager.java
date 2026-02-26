import java.util.*;

public class BookManager {

    ArrayList<Taxi> t_list = new ArrayList<>();

    void addTaxi(Taxi taxi)
    {
        t_list.add(taxi);
    }

    public void showTaxi()
    {
        System.out.println("THESE ARE THE TAXI AVAILABLE : ");
        for(Taxi t : t_list)
        {
            System.out.println(t.taxi_id+" "+t.taxi_model+" "+t.taxi_no);
        }
    }
    public void booking()
    {
        Scanner scan = new Scanner(System.in);

        System.out.print("USER_NAME :");
        String name = scan.nextLine();
        System.out.println("ENTER THE TAXI ID :");
        //scan.nextLine();
        int t_id = scan.nextInt();
        scan.nextLine();
        System.out.println("SELECT THE LOCATION LIKE A-B , B-C , C-D , D-E , E-F");
        String location = scan.nextLine();
        System.out.println("ENTER THE TIME");
        int time = scan.nextInt();
        System.out.println("BOOKING IN PROGRESS....");

        Travel_Manager travel = new Travel_Manager();
        travel.addTravel(new Travel_Detail(name,t_id,location,time));
        System.out.println("IF YOU CHECK THE TRAVEL DETAILS CLICK 1");
        int det = scan.nextInt();
        if(det==1)
        {
            travel.show_travel();
        }
        else {
            System.out.println("THANK YOU FOR YOUR RESPONSE");
        }
        System.out.println("PRESS ONE TO CONTINUE OR ZERO TO EXIT");
        int end = scan.nextInt();
        if(end == 1)
        {
            showTaxi();
            booking();
        }
    }
}
