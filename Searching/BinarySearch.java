public class BinarySearch {
    
    static int binarySearch(int arr[],int element){
        
        int end = arr.length-1;

        // while(start <= end){

        for(int start = 0;start <= end;){

            int mid = (start+end) /2;

            if(arr[mid] == element){
                return mid;
            }
            
            if(element > arr[mid]){
                start = mid+1;
            }
            else{
                end = mid - 1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[] = new int[]{1,2,3,4,5,6,7,8};
        int element = 7;

        int index = binarySearch(arr,element);
        
        if(index == -1){
            System.out.println("Not found");
        }
        else{
            System.out.println("Found At index : "+index);
        }
    }   
}
