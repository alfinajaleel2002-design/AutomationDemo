package controlsttmnts;

public class Fibnaccipg {

	public static void main(String[] args) {
		//Q1 . Fibnacci
		
		int a=0, b=1;
		System.out.print(a+" "+b);
		for(int i=2;i<10;i++) {
		  int c=a+b;
		  System.out.print(" "+c);
		  a=b;
		  b=c;
		}
		 int f=1;
		 for(int i=1;i<=7;i++) {
			 f=f*i;
			 
		 }
		 System.out.println("value of 7!="+f);
		
		
	}

}
