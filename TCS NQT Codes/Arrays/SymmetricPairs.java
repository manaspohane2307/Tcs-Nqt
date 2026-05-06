import java.util.HashMap;

public class SymmetricPairs {
    public static void main(String[] args) {
        
    }

    static void findSymmetricPairs(int[][] arr){
        int n = arr.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[j][0]==arr[i][1] && arr[j][1]==arr[i][0]){
                    System.out.println(arr[i][1] + " " + arr[i][0]);
                    break;
                }
            }
        }
    }

    static void findSymmetricPairs_optimal(int[][] arr){
        HashMap<Integer,Integer> mpp = new HashMap<>();
        int n = arr.length;
        for(int i=0;i<n;i++){
            int first = arr[i][0];
            int second = arr[i][1];
            if(mpp.containsKey(second) && mpp.get(second)==first){
                System.out.println("(" + first + second + ")");
            }
            else{
                mpp.put(first,second);
            }
        }
    }
}
