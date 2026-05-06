public class EvenOrOdd {
    public static void main(String[] args) {
        
    }

    static void evenOrOdd(int num){
        int rem = num & 1;
        if(rem==0){
            System.out.println("Even");
        }
        else{
            System.out.println("Odd");
        }
    }
}
