public class GcdOfTwoNumbers {
    public static void main(String[] args) {
        int n1=20, n2=15;
        System.out.println(gcd_optimal(n1, n2));
    }

    static int gcd(int n1, int n2){
        int gcd=1;
        for(int i=1;i<=Math.min(n1,n2);i++){
            if(n1%i==0 && n2%i==0){
                gcd=i;
            }
        }
        return gcd;
    }

    static int gcd_better(int n1, int n2){//start from min of n1 and n2
        for(int i=Math.min(n1,n2);i>0;i--){
            if(n1%i==0 && n2%i==0){
                return i;
            }
        }
        return 1;
    }

    static int gcd_subtraction(int n1, int n2) {
        if (n1 == 0) return n2;
        if (n2 == 0) return n1;

        while (n1 != n2) {
            if (n1 > n2) {
                n1 = n1 - n2;
            } else {
                n2 = n2 - n1;
            }
        }
        return n1; // When n1 == n2, that value is the GCD
    }

    static int gcd_optimal(int n1, int n2){
        while(n1>0 && n2>0){
            if(n1>n2){
                n1=n1%n2;
            }
            else{
                n2=n2%n1;
            }
        }
        if(n1==0){
            return n2;
        }
        return n1;
    }
}
