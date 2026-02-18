package Stringpkg;

public class StringMethds {

	public static void main(String[] args) {
		String s="hello";
		String s1="hello Oct batch";
		String s2="Hello";
		
		//concat()
		
		System.out.println(s.concat(s1));
		
		//contains()
		System.out.println(s1.contains(s));
		
		//eruals & equalignorecase
		System.out.println(s.equals(s2));
		System.out.println(s.equalsIgnoreCase(s2));

        //startswith &endswith
		System.out.println(s1.startsWith("hello"));
		System.out.println(s1.endsWith("Batch"));
		
		//trim()
		String s3="       welcome";
		System.out.println(s3);
		System.out.println(s3.trim());
		//length
		String s4="Good morning";
		System.out.println(s4.length());
		
		//charAt
       System.out.println(s4.charAt(5));
       //substring
       System.out.println(s4.substring(0,  4));
       
       //split
       String s5="Hello welcome to Luminar";
       String[] ar=s5.split(" ");
       for(String v:ar) {
    	   
       
       System.out.println(v);
       }
       //toCharArray
       char[] c=s5.toCharArray();
       for(char v1:c) {
    	  System.out.println(v1); 
    	   
       }
       //replace
       System.out.println(s5.replace("Hello","Hi"));
       //toUpperCSE &TOLOWER CASE
       System.out.println(s5.toUpperCase());
       System.out.println(s5.toLowerCase());
       



       
       
       
       
       
       
       
	}
	}
