public class EquilibriumIndex {
    public static void main(String[] args) {
        int[] nums = {1,-1,4};
        System.out.println(equilibriumIndex(nums)); 
    }

    static int equilibriumIndex(int[] arr){
        int n = arr.length;
        int eqindex=-1;
        for(int i=0;i<n;i++){
            int leftsum=0,rightsum=0;
            for(int j=0;j<i;j++){
                leftsum += arr[j];
            }
            for(int j=i+1;j<n;j++){
                rightsum += arr[j];
            }
            if(leftsum==rightsum){
                eqindex=i;
                break;
            }
        }
        return eqindex;
    }

    static int equilibriumIndex_optimal(int[] arr){
        int n = arr.length;
        int totalsum = 0;
        for(int i:arr){
            totalsum += i;
        }
        int lsum=0, rsum=totalsum;
        for(int i=0;i<n;i++){
            rsum-=arr[i];
            if(lsum==rsum){
                return i;
            }
            lsum+=arr[i];
        }
        return -1;
    }
}
