package org.example.DayFive;

public class Palindrome {
    public static void main(String[] args) {

        String text="LEVELL";
        int start=0;
        int end=text.length()-1;
        boolean flag=true;
        while(start < end)
        {
            if(text.charAt(start)!= text.charAt(end))
            {
                flag=false;
                break;
            }
            start++;
            end--;
        }
       if (flag)
       {
           System.out.println("Palindrome String");
       }else {
           System.out.println("Not a palindrome String");
       }


    }
}
