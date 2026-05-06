public class LinearSearch{
    public static void main(String[] args) {
        
    }

    static int linearSearch(int[] arr, int key){
        for(int i=0;i<arr.length;i++){
            if(key==arr[i]){
                return i;
            }
        }
        return -1;
    }
}