public class PositiveNegativeNumber {
    public static void main(String[] args) {
        
    }

    static void positiveNegativeNumber(int n){
        if((n>>31) == 0){
            System.out.println("positive");
        }
        else if((n>>31)==1){
            System.out.println("Negative");
        }
    }
}
