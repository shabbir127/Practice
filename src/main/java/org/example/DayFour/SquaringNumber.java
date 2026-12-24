package org.example.DayFour;

public class SquaringNumber {
    public static void main(String[] args) {

        // -4 -1 0 3 10 --> 0 1 9 16 100
        int arr[]={-4, -1, 0, 3, 10};
        int left=0;
        int right=arr.length-1;
        int k=right;
        int result []= new int[arr.length];

        while(left <= right)
        {
            int leftSquare=arr[left]*arr[left];
            int rightSquare=arr[right]*arr[right];

            if(leftSquare < rightSquare)
            {
                result[k]=rightSquare;
                k--;
                right--;
            }else {
                result[k]=leftSquare;
                k--;
                left++;
            }
        }

        for(int i=0; i<result.length;i++)
        {
            System.out.print(result[i]+" ");
        }
    }
}
