
import java.util.ArrayList;

public class PrimeNumbersInRange {
    public static void main(String[] args) {
        
    }

    static ArrayList<Integer> primeNumbersInrange(int a, int b){
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=a;i<=b;i++){
            if(primeNumber_optimal(i)){
                ans.add(i);
            }
        }
        return ans;
    }

    static boolean primeNumber_optimal(int n){
        int count=0;
        for(int i=1;i<=Math.sqrt(n);i++){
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
