package org.example.DaySix;

public class CheckPattern {
    public static void main(String[] args) {

        String text= "1111";
        String pattern= "11";
        int mataching=0;
        int index=0;
        while(true)
        {
            int FoundAt=text.indexOf(pattern,index); //("11",0)
            if(FoundAt ==-1)
            {
                break;
            }
            mataching++;
            index=FoundAt+pattern.length();
        }
       System.out.println("Count od pattern: "+ mataching);
    }
}
