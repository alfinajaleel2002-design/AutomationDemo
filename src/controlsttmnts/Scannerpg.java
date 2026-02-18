package controlsttmnts;

import java.util.Scanner;

public class Scannerpg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Enter number :");
		Scanner sc=new Scanner(System.in);
		//nextInt();
		//next();
		//nextLine();
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.println("enter your name");
        String name= sc.next();
        System.out.println(name);
      System.out.println(a+b);
	}

}
