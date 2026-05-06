import java.util.HashMap;

public class CheckIfArrayIsSubsetOfAnother {
    public static void main(String[] args) {
        int[] arr1 = {1, 3, 4, 5, 2};
        int[] arr2 = {2, 4, 3, 1, 7, 5, 15};
        System.out.println(checkSubset(arr1, arr2));
    }

    static boolean checkSubset(int[] arr1, int[] arr2){
        HashMap<Integer,Integer> mpp = new HashMap<>();
        for(int i : arr2){
            mpp.put(i, mpp.getOrDefault(i,0)+1);
        }
        for(int i : arr1){
            if(!mpp.containsKey(i)){
                return false;
            }
        }
        return true;
    }
}
