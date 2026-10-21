package Practice;

import java.util.Arrays;

public class removeduplicates {

    // 1,1,2,2,3,3,4
    static void remove(int arr[]){
        int idx=1;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i] < arr[i+1]){
                arr[idx]=arr[i+1];
                idx++;
            }
        }

        for(int i=0;i<idx;i++){
            System.out.print(arr[i]+" ");
        }
    }

    public static void main(String[] args) {
        remove(new int[]{1,1,4,4,4,5,5});
    }
}
