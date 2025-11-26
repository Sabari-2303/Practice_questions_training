package day3_programs;
class employee
{
	int empid=101;
	String emp_name="Raja";
	String city="Trivandrum";
	void display()
	{
		System.out.println("The empid is "+empid);
		System.out.println("The empname is "+emp_name);
		System.out.println("The city is "+city);
	}
}
class salary extends employee
{
	
	double da;
	double hra;
	double pf;
	double gross;
	double netpay;
	void calculatesalary(double basic)
	{
		da=0.3*basic;
		hra=0.2*basic;
		pf=0.08*basic;
		gross=basic+da+hra+pf;
		netpay=gross-pf;
		
	}
	void display()
	{
		super.display();
        System.out.println("The grosspay is "+gross);
		System.out.println("The netpay is "+netpay);
		
		
	}
}

public class E4_employeesalary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		salary obj=new salary();
		obj.calculatesalary(10000);
		obj.display();

	}

}
