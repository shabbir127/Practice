package org.example.DayOne;

import java.time.Year;
import java.util.Scanner;

public class Count_Digit {

    static void countDigit(int number)
    {
        int n=number;
        int count=0;
        while(n > 0)
        {
            n=n/10;
            count++;
        }
        System.out.println("The total number Count is: "+ count);

        //now printing left to right 1 after another in new line.

        int div=(int) Math.pow(10,count-1);
        while (div != 0)
        {
            int q=number/div;                       //1234/1000=1.234 ...234/100=2.34 ...34/10=3.4
            System.out.println(q);                  //1 ...2 ...3 ...4
            number=number%div;                      //1234%1000=234 ...234%100=34 ...34%10=4
            div=div/10;                             //1000/10=100 ...100/10=10 ...10/10=1 ...1/10=0
        }
    }

    static void resverDigit(int number)
    {
        while(number>0)
        {
            int dig=number%10; //extract the last digit
            number=number/10;  //remove the last digit
            System.out.println("Reserve digit is : "+ dig);
        }
    }

    public static void main(String[] args) {
//        System.out.print("Enter the Number please:-  ");
//        Scanner sc=new Scanner(System.in);
        int number=1234;
        countDigit(number);
        resverDigit(123);

    }
}
