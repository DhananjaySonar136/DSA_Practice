package Practice;

public class secondlargestnumber {

    static void find(int arr[]){
        int largest=Integer.MIN_VALUE;
        int second=Integer.MAX_VALUE;

        for(int i=0;i<arr.length;i++){
            if(arr[i] > largest){
                second=largest;
                largest=arr[i];
            }

            else if(arr[i] != largest && arr[i]>second){
                second=arr[i];
            }
        }

        System.out.println(largest);
        System.out.println(second);
        if(second==Integer.MIN_VALUE)
            System.out.println("not second largest");


    }


    public static void main(String[] args) {
        find(new int[]{10,20,15,18});
    }
}
