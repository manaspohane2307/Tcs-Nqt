public class PrintFibonacciUptoN {
    public static void main(String[] args) {
        
    }

    static void printFibo(int n){
        if(n==0 || n==1){
            System.out.println(n);
        }
        else{
            int[] fib = new int[n+1];
            fib[0]=0;
            fib[1]=1;
            for(int i=2;i<=n;i++){
                fib[i] = fib[i-1]+fib[i-2];
            }
            System.out.println("fibonacci series is: ");
            for(int i=0;i<=n;i++){
                System.out.println(fib[i]+" ");
            }
        }
    }

    static void printFibonacci_better(int n){
        if(n==0){
            System.out.println(0);
        }
        else{
            int secondlast=0;
            int last=1;
            int curr;
            for(int i=2;i<=n;i++){
                curr=last+secondlast;
                secondlast=last;
                last=curr;
                System.out.println(curr+" ");
            }
        }
    }

    static int fibonacci_optimal(int n){
        if(n<=1){
            return n;
        }
        int last = fibonacci_optimal(n-1);
        int slast = fibonacci_optimal(n-2);
        return last+slast;
    }
}
