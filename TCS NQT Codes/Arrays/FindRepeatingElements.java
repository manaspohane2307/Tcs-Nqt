import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class FindRepeatingElements{
    public static void main(String[] args){

    }

    static void repeatingElements(int[] arr){
        int n = arr.length;
        int[] dup = new int[n];
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    dup[count++] = arr[i];
                }
            }
        }
        //print duplicate elements
        for(int i=0;i<count;i++){
            if(i==0 || dup[i] != dup[i-1]){
                System.out.println(dup[i]+" ");
            }
        }
    }

    static void repeatingElements_better(int[] arr){
        int n = arr.length;
        Arrays.sort(arr);
        for(int i=1;i<n;i++){
            if(arr[i]==arr[i-1]){
                System.out.println(arr[i]+" ");
            }
        }
    }

    static void repeatingElements_optimal(int[] arr){
        HashMap<Integer,Integer> mpp = new HashMap<>();
        for(int i : arr){
            mpp.put(i, mpp.getOrDefault(i, 0)+1);
        }
        //print map elements
        for(Map.Entry<Integer,Integer> entry : mpp.entrySet()){
            if(entry.getValue() > 1){
                System.out.println(entry.getKey()+" ");
            }
        }
    }
}