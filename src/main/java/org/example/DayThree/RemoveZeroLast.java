package org.example.DayThree;

public class RemoveZeroLast {
    public static void main(String[] args) {
        // 0 1 0 2 3 0 4 5 2 ----> 1 2 3 4 5 2 0 0 0
        int zero=0;
        int arr[]={0, 1 ,0 ,2, 3,0, 0, 4, 5, 2};
        for(int i=1; i<arr.length;i++)
        {
            if(arr[i] != 0 && arr[i-1]==0)
            {  int temp=arr[i];
                arr[i]=arr[zero];
                arr[zero]=temp;
                zero++;
            }
        }
        for(int i=0; i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
}
