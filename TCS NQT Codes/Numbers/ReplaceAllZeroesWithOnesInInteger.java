public class ReplaceAllZeroesWithOnesInInteger {
    public static void main(String[] args){

    }

    static int replaceZeroesWithOnes(int num){
        String str_num = String.valueOf(num);
        StringBuilder sb = new StringBuilder(str_num);
        for(int i=0;i<str_num.length();i++){
            if(str_num.charAt(i)==0){
                sb.append("1");
            }
            else{
                sb.append(str_num.charAt(i));
            }
        }
        String ans = sb.toString();
        int ans_num = Integer.parseInt(ans);
        return ans_num;
    }

    static int replaceZeroesWithOnes_optimal(int num){
        if(num==0) return 1;
        int reversed=0;
        while(num>0){
            int digit = num%10;
            if(digit==0) digit=1;
            reversed = reversed*10 + digit;
            num/=10;
        }
        int ans=0;
        while(reversed>0){
            ans=ans*10+reversed%10;
            reversed/=10;
        }
        return ans;
    }
}
