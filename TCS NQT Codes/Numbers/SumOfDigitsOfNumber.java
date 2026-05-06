public class SumOfDigitsOfNumber {
    public static void main(String[] args) {
        
    }

    static int sumOfDigits(int n){
        int num=n;
        while(num>=10){
            int sum=0;
            while(num>0){
                sum+=num%10;
                num/=10;
            }
            num=sum;
        }
        return num;
    }

    static int sumOfDigits_optimal(int n){
        if(n==0){
            return 0;
        }
        return 1+(n-1)%9;
    }
}
