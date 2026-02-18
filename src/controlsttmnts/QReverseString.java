package controlsttmnts;

public class QReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       // Q4.reverse string
		String s="reverse";
		String rev="";
		
		for(int i=s.length()-1;i>=0;i--) {
			rev=rev+s.charAt(i);
		}	
		System.out.println(rev );
	}

}
