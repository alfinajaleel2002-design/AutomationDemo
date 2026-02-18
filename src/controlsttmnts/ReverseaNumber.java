package controlsttmnts;

public class ReverseaNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      int n=6534;
      int rem=0;
      int rev=0;
      while(n>0) //
      {
    	  rem=n%10;
    	  rev=rev*10+rem;
    	  n=n/10;
    	 
      }
      System.out.println("Reversed number=" +rev);
      
      //4356 n%10 remainder 4   3   5    6
      //rev=rev*10+reminder
	}

}
