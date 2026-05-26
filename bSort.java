import java.util.*;

public class bSort{
    public static void sort(int arr[], int n){
        for(int i=0; i<n-1; i++){
            for(int j=0; j<n-i-1; j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        System.out.print("Sorted array: ");
        for(int i=0; i<n; i++){
            System.out.print(arr[i]);
        }
    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of element in array: ");
        int n=sc.nextInt();
        int arr[]= new int[n];

        System.out.println("Enter numbers for the array: ");
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }

        sort(arr, n);
        sc.close();
    }
}