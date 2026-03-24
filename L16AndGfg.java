package LeetcodeorGfg;

import java.util.Arrays;

public class L16AndGfg {
    static int threeSumClosest(int[] a, int target) {
        Arrays.sort(a);
        int n =a.length;
        int maxx_difference =Integer.MAX_VALUE;
        int rest_sum =0;
        for (int i =0;i<n-2;i++)
        {
            int j =i+1;
            int k =n-1;
            while (j<k)
            {
                int sum =a[i]+a[j]+a[k];
                int difference =Math.abs(target-sum);
                if (maxx_difference>difference)
                {
                    maxx_difference =difference;
                    rest_sum =sum;
                }
               else if (sum>target)k--;
                else j++;
            }
        }
        return rest_sum;
    }
    public static void main(String[] args) {

    }

}
