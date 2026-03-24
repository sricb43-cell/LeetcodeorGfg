package LeetcodeorGfg;

public class FirstOccurenceGFG {
    static int search(int []a, int target) {
        int idx = -1;
        int n = a.length;
        int i = 0;
        int j = n - 1;
        while (i <= j) {
            int mid = (j - i) / 2 + i;
            if (a[mid] == target) {
                idx = mid;
                j = mid - 1;
            } else if (a[mid] > target) {
                j = mid - 1;
            } else i = mid + 1;
        }
        return idx;
    }
    public static void main(String[] args) {

    }

}
