import java.util.*;
public class count {
    public static int countNum(int n){
        int c=0;
        int a;
        while(n!=0){
            a=n%10;
            if(a==4){
                c++;
            }
            n/=10;
        }
        return c;
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);

        System.out.print("Enter a number: ");
        int a= sc.nextInt();

        int countNum=countNum(a);
        System.out.println("Number of 4 in the given number is "+countNum);

        sc.close();
    }
}
