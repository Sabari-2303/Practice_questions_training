package day3_programs;

import java.util.Scanner;

class Bankaccount
{
	double amount;
	double Original;
	double deposit;
	double withdraw;
	void deposit(double amount,double Original)
	{
		deposit=Original+amount;
		System.out.println(deposit);
		
	}
	void withdraw(double amount,double Original)
	{
		withdraw=Original-amount;
		System.out.println(withdraw);
		
	}
	
}
class Savingsaccount extends Bankaccount
{
	void withdraw(int bal)
	{
		if(bal<100)
		{
		 System.out.println("Account Balance is falls below 100");
		}
		else
		{
			super.withdraw(amount,Original);
		}
	}
}
public class E1_overidingclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		double amo=sc.nextDouble();
		double Ori=sc.nextDouble();
		Savingsaccount obj=new Savingsaccount();
		
		obj.deposit(amo,Ori);
		obj.withdraw(amo,Ori);

	}

}
