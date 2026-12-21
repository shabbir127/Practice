package org.example;

import java.util.Arrays;

public class Main {



    //reverse an array
    public static void reverseArray(int [] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                right--;
                left++;
            }

        }

        for(int i = 0; i < arr.length; i++) {

            System.out.print(arr[i] + " ");
        }
    }

   //palindrome String.......
    public static void palindrome(String input)
    {
        char ch[]=input.toCharArray();
        int right=ch.length-1;
        int left=0;
        boolean flag=true;

        while(left <right) {
            if (ch[left] == ch[right]) {
                left++;
                right--;

            } else {
                flag = false;
                break;
            }
        }

            if (flag)
            {
                System.out.println("Palindrome");
            }else{
                System.out.println("Not a Palindrome");
            }

    }

    //find the target
    public static void findTraget(int arr[], int target)
    {
        int left=0;
        int right=arr.length-1;
        int sum=0;
        while(left < right)
        {
            sum=arr[left]+arr[right];
            if(target == sum)
            {
                System.out.println("Index is: [" + arr[left] + " " + arr[right] +"]");
                break;
            } else if (target < sum) {
                right--;
            }else {
                left++;
            }
        }

    }

    //remove duplicate.
    public static void duplicateArray(int[] arr)
    {   int of=1;
        for(int i=1; i< arr.length-1;i++)
        {
            if(arr[i]!=arr[of-1]) // 1  1--->skip, 2 1=expect
            {
                arr[of]=arr[i];//
                of++;
            }
        }
        for(int i=0;i<of;i++)
        {
            System.out.print(arr[i]);
        }

    }

    //Removes Zeros
    public static void removeZeros(int[] arr) {
        // 0, 1, 0, 3, 12

        int of = 0;

        for (int i = 0; i < arr.length; i++) {

            if(arr[i]!=0)
            {
                arr[of]=arr[i];
                of++;
            }
        }
        System.out.println();
        while(of<arr.length)
        {
            arr[of]=0;
            of++;
        }
        System.out.println("The array created is: "+ Arrays.toString(arr));
    }

    public static void main(String[] args) {
        System.out.println("Hello, World!");

        int arr[]={1,2,3,4,5,6,7,8,9};
        int[] dup = {1, 1, 2, 2, 3, 3, 4, 5, 5};
        int[] Zeros = {0, 1, 0, 3, 12};
        //reverseArray(arr);

        String input="madamm";
        palindrome(input);
        findTraget(arr,9);
        duplicateArray(dup);
        removeZeros(Zeros);
    }
}