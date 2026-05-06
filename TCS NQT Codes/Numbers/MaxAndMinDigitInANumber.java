public class MaxAndMinDigitInANumber {
    public static void main(String[] args) {
        
    }

    static void maxAndMinDigit(int num){
        int n = num;
        int max_digit = 0;
        int min_digit = 9;
        while(n>0){
            int ld = n%10;
            max_digit = Math.max(max_digit, ld);
            min_digit = Math.min(min_digit, ld);
            n=n/10;
        }
        System.out.println("Max: " + max_digit);
        System.out.println("Min: " + min_digit);
    }
}
