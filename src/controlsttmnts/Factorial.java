package controlsttmnts;

public class Factorial {

	public static void main(String[] args) {
		//1
		//23
		//456
		int num=1;
		 for(int i=1;i<=3;i++) {
	    	  for(int j=1;j<=i;j++) {
	    		  System.out.print(num);
	    		  num++;
	    	  }
	    	  System.out.println();
	      }
		 
		 //5!
		 int f=1;
		 for(int i=1;i<=5;i++) {
			 f=f*i;
			 
		 }
		 System.out.println("value of 5!="+f);
	      
	}

}
