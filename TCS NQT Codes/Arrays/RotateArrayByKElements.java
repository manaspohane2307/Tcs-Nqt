import java.util.Arrays;

public class RotateArrayByKElements {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};
        int[] ans = rotateElementsLeft(arr, 2);
        for(int i : ans){
            System.out.print(i+" ");
        }
    }

    static int[] rotateElementsLeft(int[] arr, int k){
        int n = arr.length;
        int[] dup = new int[k];
        int[] ans = new int[n];
        //copy first k elements
        for(int i=0;i<k;i++){
            dup[i] = arr[i];
        }
        //move remaining elements to left
        for(int i=k;i<n;i++){
            ans[i-k] = arr[i];
        }
        //add front k elements to last
        for(int i=0;i<k;i++){
            ans[n-k+i] = dup[i];
        }
        return ans;
    }

    static int[] rotateElementsRight(int[] arr, int k){
        int n = arr.length;
        if(n==0) return new int[n];
        k = k%n;
        //copy last k elements
        int[] temp = Arrays.copyOfRange(arr, n-k, n);
        //shift remaining elements to right
        for(int i=n-k-1;i>=0;i--){
            arr[i+k] = arr[i];
        }
        //copy stored elements to front
        for(int i=0;i<k;i++){
            arr[i] = temp[i];
        }
        return arr;
    }

    static int[] rotateLeft(int[] arr, int k) {
        int n = arr.length;
        if (n == 0) return new int[n];

        k = k % n;

        // Store first k elements
        int[] temp = Arrays.copyOfRange(arr, 0, k);

        // Shift remaining elements to the left
        for (int i = k; i < n; i++) {
            arr[i - k] = arr[i];
        }

        // Copy stored elements to the end
        for (int i = 0; i < k; i++) {
            arr[n - k + i] = temp[i];
        }
        return arr;
    }

    /*
    For left rotation
    1. Reverse first k elements
    2. Reverse remaining n-k elements
    3. Reverse entire array
    */

    /*
    For right rotation
    1. Reverse entire array
    2. Reverse first k elements
    3. Reverse remaining n-k elements
    */

    static void reverseArray(int[] arr, int start, int end){
        while(start<end){
            //swap start and end
            int temp = start;
            start = end;
            end = temp;
            start++;
            end--;
        }
    }

    static int[] rotateElements_optimal(int[] arr, String direction, int k){
        int n = arr.length;
        if(n==0 || k==0){
            return arr;
        }
        k=k%n;
        if(direction.equals("left")){
            reverseArray(arr, 0, n-1);
            reverseArray(arr, 0, k-1);
            reverseArray(arr, k, n-1);
        }
        else if(direction.equals("right")){
            reverseArray(arr, 0, k-1);
            reverseArray(arr, k, n-1);
            reverseArray(arr, 0, n-1);
        }
        return arr;
    }
}
