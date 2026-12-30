package org.example.DayThree;

public class TwoSum {

    public static void main(String[] args) {

        int target=11;
        int arr[]={1,2,3,4,5,6,7,8,9};
        int left=0;
        int right=arr.length-1;

        while(left < right)
        {
            int sum=arr[left] + arr[right];
            if(target == sum)
            {
                System.out.println("index Number: "+ (left+1) +" "+ (right+1));
                left++;
                right --;
            }else if (target > sum)
            {
                left++;
            }else {
                right--;
            }
        }

    }
}
