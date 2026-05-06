public class PalindromeNumbersInRange{
    public static void main(String[] args) {
        
    }

    static void palindrome_range(int start, int end){
        for(int i=start;i<=end;i++){
            if(palindromeNumber(i)){
                System.out.print(i+" ");
            }
        }
    }

    static boolean palindromeNumber(int num){
        int rev=0;
        int dup = num;
        while(dup>0){
            int ld = dup%10;
            rev = rev*10+ld;
            dup = dup/10;
        }
        if(rev==num) return true;
        return false;
    }
}