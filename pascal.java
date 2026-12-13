public class pascal {
    public static void padcalTriangle(int n){
        int a[][]=new int[n][n];
        for(int i =0; i<n; i++){
            for(int s=0; s<n-i; s++){
                System.out.print(" ");
            }
            for(int j=0; j<i; j++){
                if(j==0||i==j){
                    a[i][j]=1;
                }else{
                    a[i][j]=a[i-1][j-1]+a[i-1][j];
                }
                System.out.print(a[i][j]+" a");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        padcalTriangle(6);
    }
}
