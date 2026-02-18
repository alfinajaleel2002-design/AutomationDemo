package Stringpkg;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		
	  Scanner sc =new Scanner(System.in);
	  System.out.println("Enter a String");     
	  String s=sc.next();
	  String rev="";
	  //hello   olleh
	       
	     for(int i=s.length()-1;i>=0;i--) //i=4 3 2 1 0
	     {
	    	rev=rev+s.charAt(i); //o+l=ol+l=oll+e olle+h olleh
	     }
         System.out.println("Reversed string= "+rev);

     if(s.equals(rev)) {
    	  System.out.println("Entered string is A palindrome");
      }
      else {
   	  System.out.println("Entered string is not a palindrome");
     }
	}

}
