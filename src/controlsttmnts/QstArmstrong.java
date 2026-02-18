package controlsttmnts;

public class QstArmstrong {

	public static void main(String[] args) {
		// Q12.armstrong
		
		int n=123;
		int temp=n;
		int rem=0;
		int sum=0;
		
		while(n>0) 
			{
			rem=n%10;
			sum=sum+rem*rem*rem; 
			n=n/10;
			
		}
		if(temp==sum)
		{
			System.out.println("Ëntered number is an Armstrong number");
		}
		else {
			System.out.println("Not an Armstrong number");
		}
		

	}

}
