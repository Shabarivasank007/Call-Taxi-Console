import java.util.*;
public class Login {
    private ArrayList<Customer> cust_list = new ArrayList<>();

    public void addUser(Customer cust)
    {
        cust_list.add(cust);
    }

    public Customer check(String username)
    {
        for(Customer customer : cust_list)
        {
            if(customer.cust_name.equals(username))
            {
                return customer;
            }
        }
        return null;
    }
}



