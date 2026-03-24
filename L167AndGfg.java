package LeetcodeorGfg;
import java.util.ArrayList;
public class L167AndGfg {
    static ArrayList<Integer> twoSums(int[] arr, int target) {
        ArrayList<Integer> ans = new ArrayList<>();
        int n = arr.length;
        int i = 0;
        int j = n - 1;
        while (i <= j) {
            if (arr[i] + arr[j] == target) {
                ans.add(i + 1);
                ans.add(j + 1);
                return ans;
            } else if (arr[i] + arr[j] > target) {
                j--;
            } else i++;
        }
       ans.add(-1);
        ans.add(-1);
        return ans;
    }

    static int[] twoSum(int[] arr, int target) {
        int[] ans = new int[2];
        int n = arr.length;
        int i = 0;
        int j = n - 1;
        while (i <= j) {
            if (arr[i] + arr[j] == target) {
                ans[0] = i;
                ans[1] = j;
                return ans;
            } else if (arr[i] + arr[j] > target) {
                j--;
            } else i++;
        }
        return ans;
    }

    public static void main(String[] args) {

    }
}

