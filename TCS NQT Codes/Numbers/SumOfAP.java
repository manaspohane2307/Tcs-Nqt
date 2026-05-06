public class SumOfAP {
    public static void main(String[] args) {
        
    }

    static float sumOfAp(float a, float d, int n){
        float sum=0;
        for(int i=1;i<=n;i++){
            sum += a;
            a += d;
        }
        return sum;
    }

    static float sumOfAp_optimal(float a, float d, int n){
        float sum = (n/2.0f)*(2.0f * a + (n-1)*d);
        return sum;
    }
}
