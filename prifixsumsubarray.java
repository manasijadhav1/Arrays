package Subarray;
import java.util.Arrays;
public class prifixsumsubarray {
    public static void main(String[] args) {
        int a[] = {2, 3, 4, -9, 5};
        int n = a.length;
        int p[] = new int[n];
        int sum=0;
        int maxsum=0;
        p[0] = a[0];
        for (int i = 1; i < n; i++) {
            p[i] = p[i - 1] + a[i];
        }
        for(int i=0;i<n;i++)
        {
            for(int j=i;j<n;j++)
            {
               sum=i==0?p[j]:p[j]-p[i-1];
            }
            if(sum>maxsum)
            {
                maxsum=sum;
            }

        }
        System.out.println(maxsum);
    }
}
