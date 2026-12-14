//Binary Search using Recursion 
public class BinarySearUsingRecursion {
    
    static int start = 0;
    static int end = 7;
    static int binarySearch(int arr[],int element){

        if(start > end){
            return -1;
        }

        int mid = (start + end)/2;

        if(arr[mid] == element){
            return  mid;
        }

        if(element > arr[mid]){
            start=mid +1;
            return binarySearch(arr, element);
        }
        else{
            end = mid-1;
            return binarySearch(arr, element);
        }

    }

    public static void main(String[] args) {
        int index = binarySearch(new int[]{1,2,3,4,5,6,7,8},6);    

        if(index == -1){
            System.out.println("Not found");
        }
        else{
            System.out.println("Found At index : "+index);
        }
    }
}
