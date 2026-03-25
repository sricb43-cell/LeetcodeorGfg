package LeetcodeorGfg;

public class L69AndGfg {
    static int floorSqrt(int n) {
        int i =0;
        int j =n;
        int value =0;
        while (i<=j)
        {
            int mid =i+(j-i)/2;
            if (mid*mid<n)
            {
                value =mid;
                i =mid+1;
            }
            else j =mid-1;
        }
        return value;
    }
    public static void main(String[] args) {

    }

}

