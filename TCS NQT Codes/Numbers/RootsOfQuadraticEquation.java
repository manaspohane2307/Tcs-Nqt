public class RootsOfQuadraticEquation {
    public static void main(String[] args) {
        int a = 1, b = -3, c = -10;
        roots(a, b, c);
    }

    static void roots(int a, int b, int c){
        int d=b*b-4*a*c;
        double sqrt_d = Math.sqrt(Math.abs(d));
        if(d>0){
            System.out.println("Roots are real and different");
            double r1 = (-b+sqrt_d)/(2.0*a);
            double r2 = (-b-sqrt_d)/(2.0*a);
            System.out.println(r1);
            System.out.println(r2);
        }
        else if(d==0){
            System.out.println("Roots are equal");
            double root = (-b)/(2.0*a);
            System.out.println(root);
            System.out.println(root);
        }
        else{
            System.out.println("Roots are complex");
            double realPart = (-b)/(2.0*a);
            System.out.println(realPart+"+i"+sqrt_d);
            System.out.println(realPart+"-i"+sqrt_d);
        }
    }
}
