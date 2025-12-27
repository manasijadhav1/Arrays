package Subarray;

public class kadanealgo {
    public static void main(String[] args) {
        int a[]={-2, -3, -1, -5};
        int n=a.length;
        int cursum=0;
        int maxsum=Integer.MIN_VALUE;
        for(int i=0;i<n;i++)
        {
            cursum=cursum+a[i];
            if(cursum>maxsum)
            {
                maxsum=cursum;
            }
            if(cursum<0)
            {
                cursum=0;
            }
        }
        System.out.println(maxsum);
    }
}
