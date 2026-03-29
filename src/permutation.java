import java.util.ArrayList;
import java.util.List;

public class permutation {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};

        List<Integer> current = new ArrayList<>();
        boolean[] visited = new boolean[arr.length];
        generatePermutation(arr, current, visited);
    }

    public static void generatePermutation(int[] arr, List<Integer> current, boolean[] visited) {
        if(current.size()==arr.length) {
            System.out.println(current);
            return;
        }
        for(int i=0;i<arr.length;i++){
            if(!visited[i]){
                current.add(arr[i]);
                visited[i]=true;
                generatePermutation(arr,current,visited);
                current.remove(current.size()-1);
                visited[i]=false;
            }

        }

    }

}
