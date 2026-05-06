import java.util.ArrayList;

public class GetPrimeFactorsOfANumber {
    public static void main(String[] args) {
        
    }

    static boolean checkPrime(int n){
        int count=0;
        for(int i=1;i<=Math.sqrt(n);i++){
            if(n%i==0){
                count++;
                if(i != n/i){
                    count++;
                }
            }
        }
        return count==2;
    }

    static ArrayList<Integer> getPrimeFactors(int n){
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=1;i<=Math.sqrt(n);i++){
            if(checkPrime(i) && n%i==0){
                ans.add(i);
            }
        }
        return ans;
    }

    static ArrayList<Integer> getPrimeFactors_optimal(int n){
        ArrayList<Integer> ans = new ArrayList<>();
        //divide by 2 till odd
        if(n%2==0){
            ans.add(2);
            while(n%2==0){
                n/=2;
            }
        }
        //check odd numbers from 3 to sqrt(n)
        for(int i=3;i*i<=n;i++){
            if(n%i==0){
                ans.add(i);
                while(n%i==0){
                    n/=i;
                }
            }
        }
        //if remaining n is a prime number
        if(n>1){
            ans.add(n);
        }
        return ans;
    }
}
