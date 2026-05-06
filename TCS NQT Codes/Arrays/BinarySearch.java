class BinarySearch{
    public static void main(String[] args) {
        
    }

    static int binarySearch(int[] arr, int key){
        int n = arr.length;
        int low=0, high=n-1;
        while(low<high){
            int mid = low + (high-low)/2;
            if(key==arr[mid]){
                return mid;
            }
            else if(key<arr[mid]){
                high = mid;
            }
            else if(key>arr[mid]){
                low = mid+1;
            }
        }
        return -1;
    }
}