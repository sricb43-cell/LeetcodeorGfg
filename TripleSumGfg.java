package LeetcodeorGfg;

import java.util.Arrays;

public class TripleSumGfg {
    static boolean hasTripletSum(int a[], int target) {
        Arrays.sort(a);
        int n =a.length;
        for (int i =0;i<n-2;i++)
        {
            int j =i+1;
            int k =n-1;
            int starget =target-a[i];
            while (j<k)
            {
                if (a[j]+a[k]==starget)
                {
                    return true;
                }
                else if (a[j]+a[k]>starget) {
                    k--;
                }
                else j++;
            }
        }
        return false;
    }
    public static void main(String[] args) {

    }

}
