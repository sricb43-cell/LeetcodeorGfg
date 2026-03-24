package LeetcodeorGfg;

import java.util.ArrayList;
public class L34AndGfg {
    static int[] searchRange(int[] a, int target) {
        int [] ans =new int[2];
        int fidx =-1;
        int lidx =-1;
        int n =a.length;
        int i =0;
        int j =n-1;
        while (i<=j)
        {
            int mid = (j - i) / 2 + i;
            if (a[mid] == target) {
                fidx = mid;
                j = mid - 1;
            } else if (a[mid] >target) {
                j = mid - 1;
            } else i = mid + 1;
        }
        ans[0] =fidx;
        i =0;
        j =n-1;
        while (i<=j)
        {
            int mid = (j - i) / 2 + i;
            if (a[mid] == target) {
                lidx = mid;
                i = mid + 1;
            } else if (a[mid] >target) {
                j = mid - 1;
            } else i = mid + 1;
        }
        ans[1] =lidx;
        return ans;
    }
    ArrayList<Integer> find(int arr[], int x) {
        ArrayList<Integer> ans =new ArrayList<>();
        int fidx =-1;
        int lidx =-1;
        int n =arr.length;
        int i =0;
        int j =n-1;
        while (i<=j)
        {
            int mid = (j - i) / 2 + i;
            if (arr[mid] == x) {
                fidx = mid;
                j = mid - 1;
            } else if (arr[mid] >x) {
                j = mid - 1;
            } else i = mid + 1;
        }
        ans.add(fidx);
        i =0;
        j =n-1;
        while (i<=j)
        {
            int mid = (j - i) / 2 + i;
            if (arr[mid] == x) {
                lidx = mid;
                i = mid + 1;
            } else if (arr[mid] >x) {
                j = mid - 1;
            } else i = mid + 1;
        }
        ans.add(lidx);
        return ans;
    }

    public static void main(String[] args) {

    }

}
