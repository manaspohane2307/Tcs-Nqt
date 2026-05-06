public class SumOfGp {
    public static void main(String[] args) {
        
    }

    static double gpSum(double a, double r, int n){
        double sum=0;
        double term=a;
        for(int i=0;i<n;i++){
            sum += term;
            term *= r;
        }
        return sum;
    }

    static double gpSum_optimal(double a, double r, int n){
        if(r==1){
            return a*n;
        }
        return a*(Math.pow(r,n)-1)/(r-1);
    }
}
