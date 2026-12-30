package org.example.DayTwo;

//finding first 3 maximum value
public class FirstThreeMAX {

    public static void main(String[] args) {

        int arr[]={2,3,5,6,66,12,34,56,22,78,99,56,78,61,79,84,91};
        int first=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;
        int third=Integer.MIN_VALUE;


        for(int i=1; i<arr.length; i++)
        {
            if (arr[i] > first)
            {
                third=second;
                second=first;
                first=arr[i];
            }
            else if (arr[i]> second && arr[i] != first)
            {
                third=second;
                second=arr[i];
            }
            else if (arr[i] > third && arr[i] != first && arr[i] != second)
            {
            third=arr[i];
           }

        }

        //Outputs...
        System.out.println("First Maximum Value " + first);
        System.out.println("Second Maximum Value "+ second);
        System.out.println("Third Maximum Value "+ third);
    }
}
