import java.util.Scanner;

public class E4_salary {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		double basesalary=sc.nextDouble();
		double DA=0.3*basesalary;
		double HRA=0.18*basesalary;
		double CCA=0.2*basesalary;
		double PF=0.08*basesalary;
		double Grosspay=basesalary+DA+HRA+CCA+PF;
		double Netpay=Grosspay-PF;
		System.out.println("The Net salary is "+Netpay);

	}

}
