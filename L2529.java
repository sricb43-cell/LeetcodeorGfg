package LeetcodeorGfg;

public class L2529 {
    static int maximumCount(int[] a) {
        int n =a.length;
        int i =0;
        int j =n-1;
        int noOfPositive =0;
        int noOfNegative =0;
        int idx =0;
        while (i<=j) {
            int mid = i + (j - i) / 2;
            if (a[mid] < 0) {
                idx = mid;
                i = mid + 1;
            } else j = mid - 1;
        }
        noOfNegative =i;

        i =0;
        j =n-1;
        idx =0;
        while (i<=j)
        {
            int mid =i+(j-i)/2;
            if(a[mid]>0)
            {
                idx =mid;
                j =mid-1;
            }
            else i =mid+1;
        }
        noOfPositive =n-i;
        return Math.max(noOfNegative,noOfPositive);
    }
    public static void main(String[] args) {

    }

}
