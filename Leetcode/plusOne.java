//Leetcode 66

package Leetcode;

public class plusOne {
    public static int[] plus_one(int arr[]){
        // int num=0;
        // for(int i=0; i<=arr.length-1; i++){
        //     int temp= arr[i];
        //     num= num*10+temp;
        // }
        // num+=1;
        // int num1=num;
        // int count=0;
        // while(num1!=0){
        //     num1/=10;
        //     count++;
        // }
        
        //  if (count > arr.length) {
        //     arr = new int[count];
        // }

        // for(int i=count-1; i>=0; i--){
        //     arr[i]= num%10;
        //     num/=10;
        // }
        // return arr;

        for(int i= arr.length-1; i>=0; i--){
            if(arr[i]<9){
                arr[i]= arr[i]+1;
                return arr;
            }
            arr[i]=0;
        }
        int array[]= new int[arr.length+1];
        array[0]=1;
        return array;
    }

    public static void display(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String args[]){
        int arr[]= {1,2,3};
        int array[] =plus_one(arr);
        display(array);
    }
}
