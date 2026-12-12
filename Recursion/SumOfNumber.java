//WAP to find sum of first N natural numbers. 
//Implement this useing iterative and recursive approach

class SumOfNumber{

    static int sum=0;
    static void sumN(int num){
        if(num == 0){
            return;
        }

        sum=sum+num;
        sumN(--num);
    }

    public static void main(String arg[]){
        // System.out.println(sumN(5));

        sumN(10);
        System.out.println(sum);
    }
}