public class HarshadNumber {
    public static void main(String[] args) {
        int n=378;
        System.out.println(harshadNumber_optimal(n));
    }

    static boolean harshadNumber(int n){
        int digitsum=0;
        int num=n;
        while(num>0){
            int ld = num%10;
            digitsum += ld;
            num/=10;
        }
        return n%digitsum==0;
    }

    static boolean harshadNumber_optimal(int n){
        int num=n;
        String s = Integer.toString(num);//convert num to string
        int sum=0;
        for(int i=0;i<s.length();i++){
            sum += s.charAt(i)-'0';
        }
        if(num%sum==0){
            return true;
        }
        return false;
    }
}
