public class Demo {
    public static void main(String[] args) {
        int arr[]=new int[]{1,2,3,4,5,6};

        int tsum=0;

        for(int i=0;i<arr.length;i++){
            int occur = (arr.length - i) * (i+1);
            int sum=occur * arr[i];
            tsum = sum+tsum;
        }


        System.out.println(tsum);
    }
}
