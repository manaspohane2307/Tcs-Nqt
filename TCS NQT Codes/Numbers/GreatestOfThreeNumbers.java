public class GreatestOfThreeNumbers {
    public static void main(String[] args) {
        
    }

    static void greatestOfThree(int a, int b, int c){
        if(a>b && a>c){
            System.out.println(a);
        }
        else if(b>a && b>c){
            System.out.println(b);
        }
        else{
            System.out.println(c);
        }
    }

    static int greatestOfThree_function(int a, int b, int c){
        return Math.max(a, Math.max(b,c));
    }
}
