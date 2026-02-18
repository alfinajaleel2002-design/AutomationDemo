package controlsttmnts;

public class Armstrong {
	public static void main(String[] args) {
//153 check ArmstrongNumber
		
		int n=153;
		int temp=n;
		int rem=0;
		int sum=0;
		
		while(n>0) //153
			{
			rem=n%10;//153%10=3
			sum=sum+rem*rem*rem; //0+27=27 27+125=152 152=153
			n=n/10;//153/10=15 15/10=1  1/10=0
			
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