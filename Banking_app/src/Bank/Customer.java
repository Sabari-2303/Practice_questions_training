package Bank;
import java.util.*;

public class Customer {
	long cus_id;
	String cus_name;
	double bal;
	int pin;
	void store(long customerID,String Customer_name,double Balance,int Pin)
	{
		cus_id=customerID;
		cus_name=Customer_name;
		bal=Balance;
		pin=Pin;
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		long customerID=sc.nextLong();
		String Customer_name=sc.next();
		double Balance=sc.nextDouble();
		int Pin=sc.nextInt();
		Customer obj=new Customer();
		obj.store(customerID,Customer_name,Balance,Pin);
		

	}

}
