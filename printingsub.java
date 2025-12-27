package Subarray;

public class printingsub {
    public static void main(String[] args) {
        int a[]={2,3,1,6,7};
        int n=a.length;
        for(int i=0;i<n;i++)
        {
            for(int j=i;j<n;j++)
            {
                for(int k=i;k<=j;k++) {
                    System.out.print(a[k]);
                }
                System.out.println(" ");
            }
        }
    }
}
