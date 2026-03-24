package LeetcodeorGfg;

public class SortedSearch {
    static boolean searchInSorted(int arr[], int k) {
        int n =arr.length;
        int i =0;
        int j =arr.length-1;
        while (i<=j)
        {
            int mid =(j-i)/2+i;
            if (arr[mid]==k)return true;
            else if (arr[mid]>k) {
                j =mid-1;
            }
            else i =mid+1;
        }
        return false;
    }
    public static void main(String[] args) {

    }

}
