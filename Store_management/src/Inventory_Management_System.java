import java.util.*;
class Item
{
	private String name;
	private int quantity;
	public Item(String name,int quantity)
	{
		this.name=name;
		this.quantity=quantity;
	}
	public String getName()
	{
		return name;
	}
	public void setName(String name)
	{
		this.name=name;
	}
	public int getQuantity()
	{
		return quantity;
	}
	public void setQuantity(int quantity)
	{
		this.quantity=quantity;
	}
	public void display()
	{
		System.out.println("The Item is "+name+"The item Quantity is "+quantity);
	}
}
public class Inventory_Management_System {
	private static final int MIN_QUANTITY=5;
	private static final int MAX_QUANTITY=100;
	private static HashMap<String,Item> inventory=new HashMap<>();
	private static Scanner sc=new Scanner(System.in);
	public static void main(String[] args)
	{
		int choice;
		do
		{
			System.out.println("Inventory Management System");
			System.out.println("1.Add items to the Store");
			System.out.println("2.View items in the Store");
			System.out.println("3.Issue the items");
			System.out.println("4.Remove Items");
			System.out.println("5.Exit");
			System.out.println("Enter your choice:");
			choice=sc.nextInt();
			sc.nextLine();
			switch(choice)
			{
			case 1:
				addItem();
				break;
			case 2:
				viewItems();
				break;
			case 3:
				issueItem();
				break;
			case 4:
				removeItem();
				break;
			case 5:
				System.out.println("Exiting.. Thank you");
				break;
			default:
				System.out.println("Invalid choice! Please try Again");
			}
		} while(choice!=5);
		
	}
	private static void addItem()
	{
		System.out.println("Enter item Name:");
		String name=sc.nextLine().trim();
		
		System.out.println("Enter the quantity:");
		int quantity=sc.nextInt();
		
		if(quantity<MIN_QUANTITY||quantity>MAX_QUANTITY)
		{
			System.out.println("Quantity must be between"+MIN_QUANTITY+"and"+MAX_QUANTITY);
			return;
		}
		if(inventory.containsKey(name))
		{
			Item existing=inventory.get(name);
			existing.setQuantity(existing.getQuantity()+quantity);
			if(existing.getQuantity()>MAX_QUANTITY)
			{
				existing.setQuantity(MAX_QUANTITY);
				System.out.println("Quantity excededs to max limit of"+MAX_QUANTITY);
			}
		}
		else
		{
			inventory.put(name, new Item(name,quantity));
		}
		System.out.println("Item Added Successfully");
		}
	private static void viewItems()
	{
		if(inventory.isEmpty())
		{
			System.out.println("The Store is empty");
			return;
		}
		System.out.println("Items in the Store");
		for(Item item:inventory.values())
		{
			System.out.println("Items: "+item.getName());
			System.out.println("Quantity: "+item.getQuantity());
		if(item.getQuantity()==MIN_QUANTITY)
		{
			System.out.println("Reached the lower Minimum Limit");
		}
		else if(item.getQuantity()==MAX_QUANTITY)
		{
			System.out.println("Reached the Upper Maximum Limit");
		}
			
			
			
		}
		
	}
	private static void issueItem()
	{
		System.out.println("Enter the item to be issued.");
		String name=sc.nextLine().trim();
		
		if(!inventory.containsKey(name))
		{
			System.out.println("Item not found in the Store");
			return;
		}
		System.out.println("Enter quantity to issue:");
		int quantity=sc.nextInt();
		Item item=inventory.get(name);
		if(quantity>item.getQuantity()||item.getQuantity()==5)
		{
			System.out.println("Not Enough Stock Available");
		}
		else
		{
			item.setQuantity(item.getQuantity()-quantity);
			System.out.println(" Issued Quantity "+quantity+" of "+name);
		}
	}
	private static void removeItem()
	{
		System.out.println("The item to be removed:");
		String name=sc.nextLine().trim();
		
		if(inventory.remove(name)!=null)
		{
			System.out.println("Item removed Successfully");
		}
		else
		{
			System.out.println("Item not Found");
		}
	}

}
