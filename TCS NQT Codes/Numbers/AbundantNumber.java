public class AbundantNumber {
    public static void main(String[] args) {
        
    }

    static boolean abundant(int n){
        int sum=0;
        for(int i=1;i<=Math.sqrt(n);i++){
            if(n%i==0){
                sum+=i;
                if(i != n/i){
                    sum+=(n/i);
                }
            }
        }
        sum-=n;
        return sum>n;
    }
}
