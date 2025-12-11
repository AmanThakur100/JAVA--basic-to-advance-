package module_2;

import java.util.Scanner;

public class Stringing {

    public static void main(String[] args) {

        System.out.println("hello");
        
        char c = 'a';
        String s1 = "Aman";
        
        Scanner sc = new Scanner(System.in);
        String  s2;
        
        s2 = sc.nextLine();

        System.out.println(s1.charAt(2));

        for (int i = 0; i < s1.length(); i++) {
            System.out.println(s1.charAt(i));
        }

        sc.close();

        String s3 = s1 + s2;
        System.out.println(s3);
        
        char[] arr = s1.toCharArray();
        for(char i:arr) { 
        	System.out.println(i);
        	System.out.println("\n");
        }
        
        String[] arr2 = s2.split(" ");
        
        System.out.println(s1.compareTo(s2));
        
    }
}
