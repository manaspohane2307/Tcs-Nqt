public class ArmstrongNumber {
    public static void main(String[] args) {
        
    }

    static boolean armstrongNumber(int num){
        //get number of digits
        int k = String.valueOf(num).length();
        int sum=0;
        int n = num;
        while(n>0){
            int ld = n%10;
            sum += Math.pow(ld,k);
            n/=10;
        }
        return sum==num;
    }
}
