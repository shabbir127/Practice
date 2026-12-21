package org.example.DayOne;

import java.util.Scanner;

public class Count_Digit {

    static void countDigit(int number)
    {
        int count=0;
        while(number > 0)
        {
            number=number/10;
            count++;
        }
        System.out.println("The total number Count is: "+ count);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int number=(int)sc.nextInt();
        countDigit(number);

    }
}
