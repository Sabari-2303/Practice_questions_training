package management;
import java.util.*;

class Book
{
	private int bookid;
	private String bookname;
	private String author;
	private double price;
	
	public Book(int bookid,String bookname,String author,double price)
	{
		this.bookid=bookid;
		this.bookname=bookname;
		this.author=author;
		this.price=price;
	}
	public int getbookid()
	{
		return bookid;
	}
	public String getbookname()
	{
		return bookname;
	}
	public String getauthor()
	{
		return author;
	}
	public double price()
	{
		return price;
	}
	public void display()
	{
		System.out.println("Book id"+bookid+"Book name"+bookname+"Author"+author+"Price"+price);
	}
}

public class Book_demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		ArrayList<Book> books=new ArrayList<>();
		while(true)
		{
			System.out.println("\nBook Management System");
			System.out.println("1.Add Books");
			System.out.println("2.view Books");
			System.out.println("3.Remove Books");
			System.out.println("4.Verify Book exists or not");
			System.out.println("5.Exit");
			System.out.println("Enter your Choice:");
			int choice=sc.nextInt();
			switch(choice)
			{
			case 1:
				System.out.println("Enter Book ID");
				int id=sc.nextInt();
				
				System.out.println("Enter Book name");
				String name=sc.next();
				
				System.out.println("Enter Author");
				String author=sc.next();
				
				System.out.println("Enter Price");
				double price=sc.nextDouble();
				
				books.add(new Book(id,name,author,price));
				System.out.println("Books added Successfully");
				
			case 2:
				
				if(books.isEmpty())
				{
					System.out.println("No books available in the Library");
				}
				else
				{
					System.out.println("Books available in the Library are");
					for(Book b:books)
					{
						System.out.println(b);
					}
				}
				break;
			case 3:
				int bookidtoremove=sc.nextInt();
				boolean removed=false;
				Iterator<Book> iterator=books.iterator();
				while(iterator.hasNext())
				{
					Book b=iterator.next();
					if(b.getbookid()==bookidtoremove)
					{
						iterator.remove();
						removed=true;
						System.out.println("book removed Successfully");
						break;
					}
					if(!removed)
					{
						System.out.println("Book with the remove id not found");
					}
					break;
					
					
				}
			case 4:
				int bookidtoverify=sc.nextInt();
				boolean found=false;
				for(Book b:books)
				{
					if(b.getbookid()==bookidtoverify)
					{
						System.out.println("The book is verified and found"+b);
						break;
					}
					if(!found)
					{
						System.out.println("The book with"+bookidtoverify+"is not found");
						
					}
					break;
				}
			case 5:
				System.out.println("Exiting Successfully");
				System.exit(0);
				sc.close();
			default:
				System.out.println("The book id entered is invalid");
				
				
			}
			
		}

	}

}
