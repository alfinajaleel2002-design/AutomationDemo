package arraykg;

import java.util.Scanner;

public class SummofanArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter array size");
		int size=sc.nextInt();
		int[] ar=new int[size];
		int sum=0;
		System.out.println("Enter numbers :");
		
		for(int i=0;i<size;i++)//0
		{
			ar[i]=sc.nextInt();//ar[0]=10  20;
			sum=sum+ar[i];//0+10=10 10+20=
			
		}
		System.out.println("Sum of entered numbers="+sum);
		System.out.println("Average of entered numbers="+sum/size);
	}

}
