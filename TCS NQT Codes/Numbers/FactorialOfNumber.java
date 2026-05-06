public class FactorialOfNumber {
    public static void main(String[] args) {
        
    }

    static int factorial(int n){
        if(n<=1){
            return 1;
        }
        int prod=1;
        for(int i=2;i<=n;i++){
            prod *= i;
        }
        return prod;
    }

    static int factorial_recursive(int n){
        if(n==0){
            return 1;
        }
        return n*factorial_recursive(n-1);
    }
}
