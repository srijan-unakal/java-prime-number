package primenumber;
import java.util.Scanner;
public class Primenumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("This program checks whether a given no. is prime or not ");
		while(true) {
		System.out.println("Enter a number : ");
		int a = sc.nextInt();
		int count =0;
		for (int i =2 ; i<=a/2 ; i++) {
			if (a%i==0) {
			count =count +1; 
			}
		}
		if (count ==2) {
			System.out.println(a+" is a prime number ");
		}
		else {
			System.out.println(a+" is not a prime number ");
		}
		System.out.println("Do you want to continue : Y/N ");
		char b=Character.toUpperCase(sc.next().charAt(0));
		if (b=='N') {
			System.out.println("Thank you ");
			break;
		}
		}
		sc.close();

	}

}
