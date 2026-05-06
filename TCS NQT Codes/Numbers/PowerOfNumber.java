public class PowerOfNumber {
    public static void main(String[] args) {
        
    }

    static int power(int x, int n){
        int power=1;
        for(int i=0;i<n;i++){
            power *= x;
        }
        return power;
    }

    static double power_optimal(double x, int n){
        double ans=1;
        //double orig = n;
        if(x==0||x==1){//base 0 or 1
            return x;
        }
        if(n<0){//negative power
            x=1/x;
            n = -(n+1);
            ans = ans*x;
        }
        while(n>0){
            if(n%2==1){
                ans=ans*x;
                n=n-1;
            }
            else{
                n=n/2;
                x=x*x;
            }
        }
        return ans;
    }
}
