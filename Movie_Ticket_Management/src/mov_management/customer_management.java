package mov_management;
import java.util.*;
import java.util.HashSet;
import java.util.regex.Pattern;

class Customer
{
	private String CustomerId;
	private String name;
	private String email;
	private String phno;
	
	public Customer(String CustomerId,String name,String email,String phno)
	{
		this.CustomerId=CustomerId;
		this.name=name;
		this.email=email;
		this.phno=phno;
	}
	public String getCustomerId()
	{
		return CustomerId;
	}
	public String getName()
	{
		return name;
	}
	public String getEmail()
	{
		return email;
	}
	public String getPhno()
	{
		return phno;
	}
	public void setCustomerId(String CustomerId)
	{
		this.CustomerId=CustomerId;
	}
	public void setName(String name)
	{
		this.name=name;
	}
	public void setEmail(String email)
	{
		this.email=email;
	}
	public void setPhno(String phno)
	{
		this.phno=phno;
	}
}

public class customer_management {
	private static Scanner sc=new Scanner(System.in);
	private static HashSet<Customer> customers=new HashSet<>();
	
	public static void main(String[] args)
	{
		int choice;
	
		
	    do
		{
			System.out.println("Customer Management System");
			System.out.println("Enter your choice:");
			System.out.println("1. Adding the Customer Details");
			System.out.println("2. Viewing the Customer Details");
			System.out.println("3. Removing the Customer Details");
			System.out.println("4.Exiting");
			System.out.println("Enter your choice:");
			while(!sc.hasNextInt())
			{
				System.out.println("Invalid! Enter a number");
				sc.next();
			}
		    choice=sc.nextInt();
		    sc.nextLine();
		    switch(choice)
		    {
		     case 1:
		    	addcustomer();
		        break;
		     case 2:
		        viewcustomer();
		        break;
		     case 3:
		    	 removecustomer();
		    	 break;
		     case 4:
		    	 System.out.println("Exiting");
		    	 break;
		     default:
		    	 System.out.println("Invalid choice");
		    	
		    }
	} while(choice!=4);
	}
	private static void addcustomer()
	{
		System.out.println("Enter Customer ID");
		String id=sc.next().trim();
		if(id.isEmpty())
		{
			System.out.println("Customer ID Cannot be empty");
			return;
		}
		for(Customer c:customers)
		{
			if(c.getCustomerId().equalsIgnoreCase(id))
			{
				System.out.println("Customer ID Already exists");
				return;
			}


		}
		System.out.println("Enter Customer Name");
		String name=sc.next().trim();
		if(name.isEmpty())
		{
			System.out.println("Customer name cannot be empty");
			return;
		}
		System.out.println("Enter Customer Email");
		String email=sc.next().trim();
		if(!isValidEmail(email))
		{
			System.out.println("Customer Email is not valid");
			return;
		}
		System.out.println("Enter Customer Phone Number");
		String phone=sc.next().trim();
		if(!isValidPhone(phone))
		{
			System.out.println("The phone number is not valid");
			return;
		}
		for(Customer c:customers)
		{
			if(c.getEmail().equalsIgnoreCase(email))
			{
				System.out.println("Email Already Registered");
				return;
			}
			if(c.getPhno().equals(phone))
			{
				System.out.println("Phone Number Already Registered");
				return;
			}
		}
		customers.add(new Customer(id,name,email,phone));
		System.out.println("Customer Details Added Successfully");
	

	}
	private static void viewcustomer()
	{
		if(customers.isEmpty())
		{
			System.out.println("No Customer Found in the Database");
			return;
		}
		System.out.println("Customer Details");
		System.out.println("1.View All Customers");
		System.out.println("2.View Customers by their Customer Id");
		System.out.println("Enter your choice");
		int option=sc.nextInt();
		sc.nextLine();
		if(option==1)
		{
			System.out.println("Total Customer List");
			for(Customer c:customers)
			{
				System.out.println("Customer ID: "+c.getCustomerId());
				System.out.println("Customer Name: "+c.getName());
				System.out.println("Customer Email: "+c.getEmail());
				System.out.println("Customer Phone Number: "+c.getPhno());
			}
		}
		else if(option==2)
		{
			System.out.println("Enter Customer Id to Search:");
			String id=sc.next().trim();
			
			if(id.isEmpty())
			{
				System.out.println("Customer Id can't be empty");
				return;
			}
			boolean found=false;
			for(Customer c:customers)
			{
				if(c.getCustomerId().equalsIgnoreCase(id))
				{
						System.out.println("Customer Found");
						System.out.println("Customer ID: "+c.getCustomerId());
						System.out.println("Customer Name: "+c.getName());
						System.out.println("Customer Email: "+c.getEmail());
						System.out.println("Customer Phone Number: "+c.getPhno());
						found=true;
						break;
				}
			}
			if(!found)
			{
				System.out.println("No customer found with the Customer Id"+id);
			}
		}
		else
		{
			System.out.println("Invalid choice! Please enter valid choice");
		}
	
		
	}
	private static boolean isValidEmail(String email)
	{
		String emailregex="^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$";
		return Pattern.matches(emailregex, email);
	}
	private static boolean isValidPhone(String phone)
	{
		return phone.matches("\\d{10}");
	}
	private static void removecustomer()
	{
		if(customers.isEmpty())
		{
			System.out.println("No Customer to Remove");
			return;
		}
		System.out.println("Enter Customer ID to remove:");
		String id=sc.next().trim();
		if(id.isEmpty())
		{
			System.out.println("The Customer ID to remove cannot be empty");
			return;
		}
		boolean found=false;
		Iterator<Customer> iterator=customers.iterator();
		while(iterator.hasNext())
		{
			Customer c=iterator.next();
			if(c.getCustomerId().equalsIgnoreCase(id))
			{
				iterator.remove();
				found=true;
				System.out.println("The Customer with the ID "+id+" is removed Susccessfully");
				break;
			}
		}
		if(!found)
		{
			System.out.println("No Customers found with the Customer Id"+id);
		}
		
	}

}

