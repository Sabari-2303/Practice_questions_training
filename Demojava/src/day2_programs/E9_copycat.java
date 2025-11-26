package day2_programs;
class Book
{
	String name;
	String author;
	int price;
	Book()
	{
		name="Raja";
		author="Nun";
		price=300;
	}
	Book(String a,String b)
	{
		name=a;
		author=b;
	}
	Book(String a,String b,int c)
	{
		name=a;
		author=b;
		price=c;
	}
	void display()
	{
		System.out.println("Name"+name+"Author"+author+"price"+price);
	}
}

public class E9_copycat {

	public static void main(String[] args) {
		Book obj=new Book();
		obj.display();
		Book obj1=new Book("Gooddeeds","Ramu");
		obj1.display();
		Book obj2=new Book("Harrypotter","Ranzer",300);
		obj2.display();
		
		
	}

}
