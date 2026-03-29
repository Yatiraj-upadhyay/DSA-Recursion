import java.util.ArrayList;
import java.util.List;

public class printAllSubsequence {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};

        List<Integer> current = new ArrayList<>();

        // Call your recursion function
        generateSubsequence(0, arr, current);
    }

    // 👉 YOU WRITE LOGIC HERE
    public static void generateSubsequence(int index, int[] arr, List<Integer> current) {

        // write your logic
        if(index==arr.length) {
            System.out.println(current);
            return;
        }
        //pick
            current.add(arr[index]);
            generateSubsequence(index+1,arr,current);
            //not pick
            current.remove(current.size()-1);
          generateSubsequence(index+1,arr,current);
    }
}
