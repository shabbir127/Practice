package org.example.DayThree;

public class RemoveDuplicate {

    public static void main(String[] args) {

        //1 1 2 2 3 3 4 4 5 5 6
        int arr[]={1,1,2,2,3,3,4,4,5,5,6,};
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
        System.out.println();

        int j=0;
        for(int i=1;i< arr.length;i++)
        {
            if(arr[i] != arr[j])
            {
                j++;
                arr[j]=arr[i];
            }
        }
        for(int i=0;i<=j;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
}
