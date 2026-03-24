package LeetcodeorGfg;

public class TrappingRainWater {
    static void  get_left_maxx(int [] arr,int [] left_max)
    {
        int n =arr.length;
        left_max[0] =arr[0];
        for (int i=1;i<n;i++)
        {
            left_max[i] =Math.max(left_max[i-1] ,arr[i]);
        }
    }
    static void  get_right_maxx(int [] arr,int [] right_max)
    {
        int n =arr.length;
        right_max[n-1] =arr[n-1];
        for (int i=n-2;i>=0;i--)
        {
            right_max[i] =Math.max(right_max[i+1] ,arr[i]);
        }
    }

    static int maxWater(int arr[]) {
        int n =arr.length;
        int [] left_max =new int[n];
        get_left_maxx(arr,left_max);
        int [] right_max =new int[n];
        get_right_maxx(arr,right_max);
        int sum =0;
        for (int i =0;i<n;i++)
        {
            int h =Math.min(left_max[i],right_max[i])-arr[i];
            sum+=h;
        }
        return sum;
    }
    public static void main(String[] args) {

    }

}
