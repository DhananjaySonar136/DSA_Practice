package C2W.Array;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class LeftSumArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[]{-3,6,2,4,5,2,8,-9,3,1};

    //=================== TC = O(Q*N) ===================
        // int query=3;
        // for(int i=0;i<query;i++){

        //     int index=sc.nextInt();
        //     int max=Integer.MIN_VALUE;
        //     for(int j=0;j<=index;j++){
        //         if(arr[j]>max){
        //             max=arr[j];
        //         }
        //     }
        //     System.out.println(max);
        // }


    //============================= TC = O(Q+N)   which is eqauls to O(N)
    //Concept of LeftMax Array calculate the maximum element and store it at its own place if it is maximum in left
    
    
        // int leftMax[]=new int[arr.length];

        // leftMax[0]=arr[0];
        // for(int i=1;i<arr.length;i++){
        //     if(arr[i] < leftMax[i-1] ){
        //         leftMax[i]=leftMax[i-1];
        //     }
        //     else{
        //         leftMax[i]=arr[i];
        //     }
        // }

        // System.out.println(Arrays.toString(leftMax));

        // int query=3;
        // for(int i=0;i<query;i++){
        //     int index=sc.nextInt();

        //     System.out.println(leftMax[index]);
        // }



    // Inplace we donot use extra space(extra array)

        for(int i=1;i<arr.length;i++){
            if(arr[i-1]>arr[i]){
                arr[i]=arr[i-1];
            }
        }

        System.out.println(Arrays.toString(arr));


    }
}
