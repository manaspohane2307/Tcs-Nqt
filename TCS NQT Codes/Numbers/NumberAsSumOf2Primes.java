public class NumberAsSumOf2Primes {
    public static void main(String[] args) {
        
    }

    static boolean sumOfPrimes(int n){
        return (isPrime(n)&&isPrime(n-2));
    }

    static boolean isPrime(int n){
        int count=0;
        for(int i=1;i*i<=n;i++){
            if(n%i==0){
                count++;
                if(i!=n/i){
                    count++;
                }
            }
        }
        return count==2;
    }
}
