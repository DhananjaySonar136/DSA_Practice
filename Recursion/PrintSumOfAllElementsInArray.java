public class PrintSumOfAllElementsInArray {
    

    static int i=0;
    static int sum=0;
    static int arraySum(int arr[],int itr){
        if(i == arr.length-1){
            return arr[arr.length-1];
        }

        return arr[i] + arraySum(arr,++i);
    }

    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        System.out.println(arraySum(arr,0));
    }
}
