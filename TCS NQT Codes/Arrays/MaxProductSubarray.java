public class MaxProductSubarray {
    public static void main(String[] args) {
        
    }

    static int maxProduct(int[] arr){
        int n = arr.length;
        int maxprod = arr[0];
        for(int i=0;i<n;i++){
            int prod = 1;
            for(int j=i;j<n;j++){
                prod *= arr[j];
                maxprod = Math.max(maxprod,prod);
            }
        }
        return maxprod;
    }

    static int maxprod_optimal1(int[] arr){
        int n = arr.length;
        int pre=1, suff=1;
        int maxprod = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(pre==0){
                pre=1;
            }
            if(suff==0){
                suff=1;
            }
            pre *= arr[i];
            suff *= arr[n-i-1];
            maxprod = Math.max(maxprod, Math.max(pre,suff));
        }
        return maxprod;
    }

    static int maxprod_optimal2(int[] arr){
        int n = arr.length;
        int res = arr[0];
        int maxprod = arr[0];
        int minprod = arr[0];
        for(int i=1;i<n;i++){
            int curr = arr[i];
            if(curr<0){
                int temp = maxprod;
                maxprod = minprod;
                minprod = temp;
            }
            maxprod = Math.max(maxprod*curr, curr);
            minprod = Math.min(minprod*curr, curr);
            res = Math.max(res,maxprod);
        }
        return res;
    }
}
