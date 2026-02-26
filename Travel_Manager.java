import java.util.*;

public class Travel_Manager {
    ArrayList<Travel_Detail> travel_list = new ArrayList<>();

    void addTravel(Travel_Detail travel)
    {
        for(Travel_Detail trip : travel_list)
        {
            if(travel.t_id == trip.t_id && travel.time == trip.time)
            {
                System.out.println("EITHER TIME OR TAXI IS NOT AVAILABLE AT THIS MOMENT!!");
                return;
            }
        }
        travel_list.add(travel);
        System.out.println("TAXI BOOKED SUCCESSFULLY!!");
    }

    void show_travel()
    {
        for(Travel_Detail t : travel_list)
        {
            System.out.println("Name :"+t.cust_name+" Taxi_id : "+t.t_id+" Location "+t.location+" Time : "+t.time);
        }
    }

}
