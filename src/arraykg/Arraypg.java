package arraykg;

import java.util.Scanner;

public class Arraypg {

	public static void main(String[] args) {
		//
     Scanner sc=new Scanner(System.in);
     //int arraySize=sc.nextInt();
     int[] a=new int[10];
     System.out.println("Enter numbers :");
     for(int i=0;i<10;i++)//i=0,1
     {
    	 a[i]=sc.nextInt();//a[0]=10; a[1]=20;
     }
     System.out.println("Entered numbers are :");
     for(int i=0;i<10;i++) {
    	 System.out.println(a[i]);
     }
	}

}
