package Stringpkg;

import java.util.Scanner;

public class RevereseString3testing {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
       System.out.println("Enter a sentance :");
       
       String sentence=sc.nextLine();
       String []words= sentence.split(" ");
       
       System.out.println("Reversed sentence : ");
       
       for(int i=words.length-1;i>=0;i--) {
    	   System.out.println(words[i]+"");
    	   
 
    	   }
       }
       
       
       
	}


