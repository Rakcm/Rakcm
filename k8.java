 import java.util.Scanner;
 public class k8 {
    public static void main(String[] args) {
        int n,sum=0;
        Scanner r=new Scanner(System.in);
        System.out.println("size of array:");
        n=r.nextInt();
        int a[]=new int[n];
        System.out.println("enter a element:");
        for(int i=0;i<n;i++){
            a[i]=r.nextInt();
            sum=sum+a[i];
        }
        System.out.println("sum of the array is:"+sum);
    }
    
}
