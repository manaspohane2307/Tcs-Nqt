public class SumOfNumbersInRange {
    public static void main(String[] args) {
        
    }

    static int sumInRange(int l, int r){
        int sum=0;
        for(int i=l;i<=r;i++){
            sum+=i;
        }
        return sum;
    }

    static int sumInRange_optimal(int l, int r){//sum(r)-sum(l-1)
        int right_sum = r*(r+1)/2;
        int left_sum = (l-1)*(l)/2;
        return right_sum-left_sum;
    }
}
