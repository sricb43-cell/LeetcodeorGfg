package LeetcodeorGfg;

public class L35AndGfg {
    // GFg
    static int findFloor(int[] arr, int x) {
        int n =arr.length;
        int i =0;
        int j =n-1;
        int idx =-1;
        while (i<=j)
        {
            int mid =i+(j-i)/2;
            if (arr[mid]>x)j =mid-1;
            else
            {
                idx =mid;
                i =mid+1;
            }
        }
        return idx;
    }

    //LEETCODE
    static int searchInsert(int[] a, int x) {
        int n=a.length;
        int i =0;
        int j =n-1;
        while (i<=j)
        {
            int mid =i+(j-i)/2;
            if (a[mid]==x)return mid;
            else if (a[mid]<x) {
                i = mid + 1;
            }
            else j=mid-1;
        }
        return j+1;
    }
    public static void main(String[] args) {

    }

}
