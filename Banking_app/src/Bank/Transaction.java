package Bank;
import java.util.*;
public class Transaction extends Customer{
	void deposit(double Deposit,double bal)
	{
		bal=bal+Deposit;
	}
	void withdrawl(double withdrawl,double bal)
	{
		bal=bal-withdrawl;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		double Deposit=sc.nextDouble();
		double withdrawl=sc.nextDouble();
		Customer obj=new Customer();
		obj.deposit(Deposit,Balance);
		obj.withdrawl(withdrawl,Balance);

	}

}
