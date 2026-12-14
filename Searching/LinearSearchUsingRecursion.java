public class LinearSearchUsingRecursion {
    
    static int i=0;
    static int linearSearch(int arr[],int ele){

        if(i == arr.length){
            return -1;
        }

        if(arr[i] == ele){
            return i;
        }

        i++;
        return linearSearch(arr, ele);

    }

    public static void main(String[] args) {
        int index = linearSearch(new int[]{1,2,3,4,5}, 2);

        if(index == -1)
            System.out.println("Not Found");
        else
            System.out.println("Found at index : "+index);
    }
}
