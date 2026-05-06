import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Collections;

public class SortElementsByFrequency {
    public static void main(String[] args) {
        
    }

    static int[] sortByFrequency(int[] arr){
        Arrays.sort(arr);
        int n = arr.length;
        //store frequency
        HashMap<Integer,Integer> mpp = new HashMap<>();
        for(int i=0;i<n;i++){
            mpp.put(arr[i],mpp.getOrDefault(arr[i], 0)+1);
        }
        //convert to list of pairs
        ArrayList<int[]> list = new ArrayList<>();
        for(int key : mpp.keySet()){
            list.add(new int[]{key, mpp.get(key)});
        }
        //sort list on basis of frequency
        Collections.sort(list, (a,b) -> b[1]-a[1]);
        //overwrite original array
        int idx=0;
        for(int[] p : list){
            int val = p[0];
            int count = p[1];
            while(count-->0){
                arr[idx++] = val;
            }
        }
        return arr;
    }

    static int[] sortByFrequeny_optimal(int[] arr){
        //store frequency
        HashMap<Integer,Integer> mpp = new HashMap<>();
        for(int i : arr){
            mpp.put(i, mpp.getOrDefault(i, 0)+1);
        }
        //put in arraylist
        ArrayList<Integer> list = new ArrayList<>();
        for(int num: arr){
            list.add(num);
        }
        //custom comparator
        Collections.sort(list,(a,b)-> {
            if(!mpp.get(a).equals(mpp.get(b))){
                return mpp.get(b) - mpp.get(a);
            }
            else{
                return a-b;
            }
        });
        for(int i=0;i<arr.length;i++){
            arr[i] = list.get(i);
        }
        return arr;
    }
}
