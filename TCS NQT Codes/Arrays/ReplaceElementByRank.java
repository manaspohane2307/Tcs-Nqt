import java.util.ArrayList;
import java.util.HashSet;
import java.util.Arrays;
import java.util.HashMap;

public class ReplaceElementByRank {
    public static void main(String[] args) {
        
    }

    static ArrayList<Integer> replaceByRank(int[] arr){
        ArrayList<Integer> ranklist = new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            //create set for each element
            HashSet<Integer> set = new HashSet<>();
            for(int j=0;j<arr.length;j++){
                if(arr[j] < arr[i]){
                    set.add(arr[j]);
                }
            }
            int rank = set.size() + 1;
            ranklist.add(rank);
        }
        return ranklist;
    }

    static int[] replaceByRank_optimal(int[] arr){
        int n = arr.length;
        int[] duplicate = arr.clone();
        HashMap<Integer,Integer> mpp = new HashMap<>();
        Arrays.sort(duplicate);
        int rank=1;
        for(int num : duplicate){
            if(!mpp.containsKey(num)){
                mpp.put(num, rank);
                rank++;
            }
        }
        int[] result = new int[n];
        for(int i=0;i<n;i++){
            result[i] = mpp.get(arr[i]);
        }
        return result;
    }
}
