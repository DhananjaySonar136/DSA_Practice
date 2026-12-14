public class LinearSearch {
    
    static int linearSearch(int arr[],int element){
        for(int i=0;i<arr.length;i++){
            if(arr[i] == element){
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int index = linearSearch(new int[]{1,2,3,4,5},3);

        if(index == -1){
            System.out.println("Not found");

        }
        else
            System.out.println("Found at index : "+index);

    }
}
