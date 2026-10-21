package RotatingArray;

import java.util.Arrays;

public class rightrotate {


    //here we use temp array and store elements in part

    // static int[] right(int arr[],int k){

    //     //if k value greater then array length then problem occurs
    //     //suppose k=15 and array length=10 then if 10 time rotated then same array comes 
    //     //so rotate array only 5 times  which is 15 % 10 = 5 
    //     k=k%arr.length;

    //     int temp[]=new int[arr.length];

    //     //storing arr element from k to arr.length in temp from 0
    //     int count=0;
    //     for(int i=arr.length-k-1;i<arr.length;i++){
    //         temp[count]=arr[i];
    //         count++;
    //     }

    //     //storing arr element from 0 to k in temp next to where first loop count stops
    //     for(int i=0;i<arr.length-k-1;i++){
    //         temp[count]=arr[i];
    //         count++;
    //     }

    //     //storing temp array in arr array 
    //     for(int i=0;i<arr.length;i++){
    //         arr[i]=temp[i];
    //     }

    //     return arr;
    // }
    

    //here we do in-place where we reverse array from 0 to k   and   k+1 to arr.length
    static int[] right(int arr[],int k){
        
        k=k%arr.length;
        //0 to k reversed
        for(int i=0;i<k/2;i++){
            int temp=arr[i];
            arr[i]=arr[k-i-1];
            arr[k-i-1]=temp;    
        }
 

        int count=0;
        for(int i=k;i<(arr.length+k+1)/2;i++){
            int temp=arr[i];
            arr[i]=arr[arr.length-1-count];
            arr[arr.length-1-count]=temp;

            count++;
        }
System.out.println(Arrays.toString(arr));
        
        for(int i=0;i<arr.length/2;i++){
            int temp=arr[i];
            arr[i]=arr[arr.length-1-i];
            arr[arr.length-1-i]=temp;
        }
        
        return arr;

    }


    public static void main(String[] args) {
        int arr[]=new int[]{1,2,3,4,5,6,7};
        int res[]=right(arr,11);

        System.out.println(Arrays.toString(res));
    }
}
