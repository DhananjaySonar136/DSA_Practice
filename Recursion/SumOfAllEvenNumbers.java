public class SumOfAllEvenNumbers {


    

// Normal way
    // static int sumEven(int num){
    //     int sum=0;
    //     for(int i=0;i<=num;i++){
    //         if(i%2==0){
    //             sum=sum+i;
    //         }
    //     }
    //     return sum;
    // }

//By recursion

//  // start from N to 0
    // static int sum=0;
    // static int sumEven(int num){
        
    //     if(num == 0){
    //         return 0;
    //     }
    //         if(num%2==0){
    //             sum=sum+num;
    //         }
    //     sumEven(--num);
    //     return sum;
    // }


     //start from N to 0
    static int sum=0;
    static int i=1;
    static int sumEven(int num){
        
        if(num == 0){
            return 0;
        }

        if(i%2==0){
            sum=sum+i; 
        }

        i++;
        sumEven(--num);
        return sum;
    }

    
    public static void main(String[] args) {
        System.out.println(sumEven(10));
    }
}
