import java.util.*;
public class NumberCharacterstics {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);

        //taking a number input from user
        System.out.print("Enter a number: ");
        int num= sc.nextInt();

        //storing the value in another variable to use further
        int original=num;


        //check if number is positive, negative or zero
        if(num<0){
            System.out.println("Negative number.");
        }else if(num>0){
            System.out.println("Positive number.");
        }else{
            System.out.println("Zero");
        }

        //check composition
        int count=0;
        int once=num%10;
        int tense= (num/10)%10;
        while(num!=0){
            num/=10;
            count++;
        }
        System.out.println("At once place: "+once);
        System.out.println("At tense place: "+tense);
        System.out.println("Number of digits: "+count);

        //check even or odd
        if(original%2==0){
            System.out.println("Even number.");
        }else{
            System.out.println("Odd number.");
        }

        sc.close();
    }
}
