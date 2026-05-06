public class StrongNumber {
    public static void main(String[] args) {
        
    }

    static int factorial(int n){
        int fact=1;
        if(n==0 || n==1){
            return n;
        }
        for(int i=2;i<=n;i++){
            fact *= i;
        }
        return fact;
    }

    static boolean strongNumber(int n){
        int fact_sum=0;
        int num=n;
        while(num>0){
            int ld=num%10;
            int ld_fact = factorial(ld);
            fact_sum += ld_fact;
            num/=10;
        }
        return n==fact_sum;
    }
}
