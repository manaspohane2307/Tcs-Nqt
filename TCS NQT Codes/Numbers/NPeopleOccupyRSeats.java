public class NPeopleOccupyRSeats {
    public static void main(String[] args) {
        
    }

    static int factorial(int n){
        if(n<=1){
            return 1;
        }
        int prod=1;
        for(int i=2;i<=n;i++){
            prod *= i;
        }
        return prod;
    }

    static int nPeopleRSeats(int n, int r){
        return factorial(n)/factorial(n-r);
    }

    static int nPeopleRSeats_alter(int n, int r){
        int ans=1;
        for(int i=n;i>=n-r+1;i--){
            ans*=i;
        }
        return ans;
    }
}
