public class ReverseDigitsOfNumber {
    public static void main(String[] args) {
        
    }

    static int reverseDigits(int num){
        int n = num;
        int sum=0;
        while(n>0){
            int ld = n%10;
            sum = sum*10 + ld;
            n=n/10;
        }
        return sum;
    }
}
