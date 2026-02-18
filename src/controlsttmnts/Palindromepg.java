package controlsttmnts;

public class Palindromepg {

	public static void main(String[] args) {
		// Q3.
		
		int n=131,rev=0,temp=n;
		
		while(n>0) {
			int d =n%10;
			rev=rev*10+d;
			n=n/10;
		}
		if(rev == temp)
			System.out.println("palindrome");
		else
			System.out.println("not palindrome");
	}

}