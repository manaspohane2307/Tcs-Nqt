public class AddTwoFractions {
    public static void main(String[] args) {
        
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

    static int lcm(int n1, int n2){
        int gcd=gcd_optimal(n1, n2);
        return n1*n2/gcd;
    }

    static void add_fraction(int num1, int den1, int num2, int den2){
        int lcm = (den1*den2)/gcd_optimal(den1,den2);
        int newnum1 = num1*(lcm/den1);
        int newnum2 = num2*(lcm/den2);
        int resnum = newnum1+newnum2;
        int resden = lcm;
        int common = gcd_optimal(resnum, resden);
        resnum/=common;
        resden/=common;
        System.out.println(resnum + "/" + resden);
    }
}
