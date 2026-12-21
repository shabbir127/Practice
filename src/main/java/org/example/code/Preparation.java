package org.example.code;

public class Preparation {

    //prime number
    static  void primeCheck(int s, int l )
    {


        for(int start=s;start * start <=l ;start++)
        {
            if(start%2==0)
            {
                System.out.println("Not a prime"+ start);
                break;
            }else {
                System.out.println(" prime"+ start);
            }
        }
    }
    public static void main(String[] args) {


        primeCheck(11, 34);
    }
}
