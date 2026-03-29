import java.util.ArrayList;
import java.util.List;

public class combinationSum {
    public static void main(String[] args) {

        int[] arr = {2, 3, 6, 7};
        int target = 7;

        List<Integer> current = new ArrayList<>();

        generateCombination(0, arr, target, current);
    }

    // 👉 YOU WRITE LOGIC HERE
    public static void generateCombination(int index, int[] arr, int target, List<Integer> current) {

        // write your logic
        //base case
        if(target==0) {
            System.out.println(current);
            return;
        }
        if(index==arr.length ) {
            return;
        }


        if(arr[index]<=target) {
            current.add(arr[index]);
            generateCombination(index, arr, target-arr[index], current);
            current.remove(current.size()-1);
        }

        generateCombination(index+1,arr,target,current);

    }
}
