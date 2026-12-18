package java_assesment;
import java.util.*;
public class stockprice {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int minprice=Integer.MAX_VALUE;
        int minday=0;
        int maxprofit=0;
        int buyday=-1;
        int sellday=-1;

        for(int i=0;i<n;i++){
            if(arr[i]<minprice){
                minprice=arr[i];
                minday=i+1;
            } else if (arr[i]-minprice>maxprofit) {
                maxprofit=arr[i]-minprice;
                buyday=minday;
                sellday=i+1;

            }
        }
        int unlimitedprofit = 0;
        for (int i=1;i<n;i++) {
            if (arr[i]>arr[i-1]) {
                unlimitedprofit += arr[i]-arr[i-1];
            }
        }
        System.out.println(maxprofit+" "+ buyday+" "+sellday);
        System.out.print(unlimitedprofit);
    }
}
