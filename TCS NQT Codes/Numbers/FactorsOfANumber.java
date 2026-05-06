import java.util.ArrayList;

public class FactorsOfANumber{
    public static void main(String[] args){

    }

    static ArrayList<Integer> factorsOfNumber_optimal(int n){
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=1;i*i<=n;i++){
            if(n%i==0){
                ans.add(i);
                if(i != n/i){
                    ans.add(n/i);
                }
            }
        }
        return ans;
    }
}