import java.util.*;
public class Prime {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);

        System.out.print("Enter the number to check: ");
        int num= sc.nextInt();

        boolean prime=true;

        for(int i=2; i<num/2; i++){
            if(num%i==0){
                prime=false;
                break;
            }
        }

        if(prime){
            System.out.println("The given number is a prime number.");
        }else{
            System.out.println("The given number is not a prime number.");
        }

        //count digit
        int count=0;
        while(num!=0){
            num/=10;
            count++;
        }
        System.out.print("Number of digit in the given number: "+count);
        sc.close();
    }
}
