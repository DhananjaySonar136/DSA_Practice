package C2W.Array;

import java.util.Scanner;

//Time COmplexity O(Q+N)
public class PrefixSum {

    static Scanner sc=new Scanner(System.in);

    static void prefix(int arr[],int query){

        int prefixarr[]=new int[arr.length];

        int sum=arr[0];
        prefixarr[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            sum=sum+arr[i];           
            prefixarr[i]=sum;
        }

        for(int i=0;i<query;i++){
            System.out.println("enter  start :");
            int start=sc.nextInt();
            System.out.println("enter  end :");
            int end=sc.nextInt();

            int total= prefixarr[end] - prefixarr[start-1];
            System.out.println(start+" : "+end+" = "+total);

        }
        //System.out.println(Arrays.toString(prefixarr));
    }
    public static void main(String[] args) {
        
        int arr[]=new int[]{5,2,4,3,7};
        System.out.println("Enter Query No. :");
        int query=sc.nextInt();
        prefix(arr,query);
    }
}
