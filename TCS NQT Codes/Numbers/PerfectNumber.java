public class PerfectNumber {
    public static void main(String[] args) {
        System.out.println(perfect_number(6));
    }

    static boolean perfect_number(int n){
        int sum=0;
        for(int i=1;i<=Math.sqrt(n);i++){
            if(n%i==0){
                sum+=i;
                if(i!=n/i){
                    sum+= n/i;
                }
            }
        }
        sum = sum-n;
        return sum==n;
    }
}
