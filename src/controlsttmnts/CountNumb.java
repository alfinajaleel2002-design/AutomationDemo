package controlsttmnts;

public class CountNumb {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      int n =45676;
      
      int count=0;//1
      
      while(n>0)//45
    	  {
    	  n=n/10;
    	  count++;
      }
      System.out.println("Count of digits="+count);
	}

}
