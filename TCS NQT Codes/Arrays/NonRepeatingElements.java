import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class NonRepeatingElements{
    public static void main(String[] args) {
        
    }

    static void nonRepeating(int[] arr){
        int n = arr.length;
        int[] nondup = new int[n];
        int count=0;
        for(int i=0;i<n;i++){
            int flag=0;
            for(int j=i+1;j<n;j++){
                if(arr[i] == arr[j] && i!=j){
                    flag=1;
                    break;
                }
            }
            if(flag==0){
                nondup[count++] = arr[i];
            }
        }
        for(int i=0;i<count;i++){
            System.out.println(nondup[i]);
        }
    }

    static void nonRepeating_better(int[] arr){
        Arrays.sort(arr);
        int n = arr.length;
        //handle first element
        if(arr[0] != arr[1]){
            System.out.println(arr[0]+" ");
        }
        //handle middle elements
        for(int i=1;i<n-1;i++){
            if(arr[i-1] != arr[i] && arr[i] != arr[i+1]){
                System.out.println(arr[i]+" ");
            }
        }
        //handle last element
        if(arr[n-2] != arr[n-1]){
            System.out.println(arr[n-1]);
        }
    }

    static void nonRepeating_optimal(int[] arr){
        HashMap<Integer,Integer> mpp = new HashMap<>();
        for(int i : arr){
            mpp.put(i,mpp.getOrDefault(i,0)+1);
        }
        for(Map.Entry<Integer,Integer> entry : mpp.entrySet()){
            if(entry.getValue()==1){
                System.out.println(entry.getKey()+" ");
            }
        }
    }
}