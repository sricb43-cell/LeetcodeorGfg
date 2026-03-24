package LeetcodeorGfg;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class L15AndGfg {
    static List<List<Integer>> threeSum(int[] a) {
        Arrays.sort(a);
        List<List<Integer>> ans =new ArrayList<>();
        int n =a.length;
        for (int i =0;i<n-2;i++)
        {
            if (i>0 && a[i]==a[i-1])continue;
            int j =i+1;
            int k =n-1;
            int target =-1*a[i];
            while (j<k)
            {
                if (a[j]+a[k]==target)
                {
                    ans.add(Arrays.asList(a[i], a[j], a[k]));
                    j++;
                    k--;
                    while (j<k && a[j]==a[j-1])
                    {
                        j++;
                    }
                    while (j<k && a[k]==a[k+1])
                    {
                        k--;
                    }
                }
                else if (a[j]+a[k]>target) {
                    k--;
                }
                else j++;
            }
        }
        return ans;
    }
     static ArrayList<ArrayList<Integer>> triplets(int[] a) {
        ArrayList<ArrayList<Integer>> ans =new ArrayList<>();
         Arrays.sort(a);
         int n =a.length;
         for (int i =0;i<n-2;i++)
         {
             if (i>0 && a[i]==a[i-1])continue;
             int j =i+1;
             int k =n-1;
             int target =-1*a[i];
             while (j<k)
             {
                 if (a[j]+a[k]==target)
                 {
                     ans.add(new ArrayList<>(Arrays.asList(a[i], a[j], a[k])));
                     j++;
                     k--;
                     while (j<k && a[j]==a[j-1])
                     {
                         j++;
                     }
                     while (j<k && a[k]==a[k+1])
                     {
                         k--;
                     }
                 }
                 else if (a[j]+a[k]>target) {
                     k--;
                 }
                 else j++;
             }
         }
         return ans;
    }
    public static void main(String[] args) {

    }

}

