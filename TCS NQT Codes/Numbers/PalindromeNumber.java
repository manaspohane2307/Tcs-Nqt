public class PalindromeNumber{
    public static void main(String[] args) {
        int num = 122333221;
        System.out.println(palindromeNumber(num));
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