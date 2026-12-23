import java.util.Scanner;
public class reverse{
    static void merge(int[] arr, int l, int m, int r){
        int n1=m-l+1;
        int n2=r-m;
        int[] a=new int[n1];
        int[] b=new int[n2];
        for(int i=0; i<n1; i++){
            a[i]=arr[l+i];
        }
        for(int j=0; j<n2; ++j){
            b[j]=arr[m+1+j];
        }
        int i=0;
        int j=0;
        int k=l;
        while(i<n1 && j<n2){
            if(a[i]>=b[j]){
                arr[k]=a[i];
                i++;
            }
            else{
                arr[k]=b[j];
                j++;
            }
            k++;
        }
        while(i<n1){
            arr[k]=a[i];
            i++;
            k++;
        }
        while(j<n2){
            arr[k]=b[j];
            j++;
            k++;
        }
    }
    static void sort(int[] arr, int l, int r){
        if(l<r){
            int m=l+(r-l)/2;
        sort(arr, l, m);
        sort(arr, m+1, r);
        merge(arr, l, m, r);
        }
    }
    static void printarr(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the amount of elements you would like in the array: ");
        int amount=sc.nextInt();
        int[] arr=new int[amount];
        System.out.println("enter the elements: ");
        for(int i=0; i<amount; i++){
            arr[i]=sc.nextInt();
        }
        reverse ob=new reverse();
        ob.sort(arr, 0, amount-1);
        ob.printarr(arr);
    }
}