public class CountTheNumberOfDigitInNumber {
    
    static int digit=0;
    static int countDigit(int num){
        if(num == 0){
            return 0;
        }
        digit++;

        countDigit(num/10);

        return digit;
    }

    public static void main(String[] args) {
        System.out.println(countDigit(1234));
    }
}
