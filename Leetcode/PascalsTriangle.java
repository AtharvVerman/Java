//LeetCode 118

package Leetcode;

public class PascalsTriangle {
    public static void pascalsTriangle(int rows){
        int array[][]= new int[rows][rows];
        for(int i= 0; i<rows; i++){
            for(int j=0; j< rows -i -1; j++){
                System.out.print(" ");
            }
            for(int j= 0; j<=i; j++){
                if(j==0 || i==j){
                    array[i][j]=1;
                }else{
                    array[i][j]= array[i-1][j-1]+array[i-1][j];
                }
                System.out.print(array[i][j]+" ");
            }
            System.out.println();
        }
    }

    public static void main(String args[]){
        int rows= 5;
        pascalsTriangle(rows);
    }
}
