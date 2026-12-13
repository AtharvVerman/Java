<<<<<<< HEAD
//a) Check whether two numbers are prime to each other or not OR evaluate the HCF of two numbers.
//b) Find LCM of two number

import java.util.*;

//function to find if two number is coprime or not
public class LCM{
    public static void coprime(int a, int b){
        
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter first number: ");
        int a=sc.nextInt();
        System.out.print("Enter second number: ");
        int b=sc.nextInt();
        

        sc.close();
    }

=======
import java.util.*;
// import java.Math.*;
public class LCM{
    //Function to find the gcd of given two numbers
    public static int GCD(int a, int b){
        while(b!=0){
            int temp=a;
            b=a%b;
            a=temp;
        }
        return a;
    }

    //check if number given are coprime.
    public static void coprime(int a){
        if(a==1){
            System.out.println("The given numbers are coprime.");
        }else{
            System.out.println("The given numbers are not a coprime.");
        }
    }

    //find lcm of the numbers.
    public static void lcm(int a, int b){
        int mx=Math.max(a,b);
        while(true){
            if(mx%a==0 && mx%b==0){
                System.out.println("LCM of given numbers is: "+mx);
                break;
            }
            mx++;
        }
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int a=sc.nextInt();
        System.out.print("Enter the second number: ");
        int b=sc.nextInt();

        System.out.print("Enter \n1. For Coprime.\n2. For LCM.\n3. GCD.\n4. For all three.\n5. To stop the program. : ");
        int c=sc.nextInt();


        int gcd=GCD(a,b);

        
        //switch for the users choice
        
        switch(c){
            case 1:
                coprime(gcd);
                break;
            case 2:
                lcm(a,b);
                break;
            case 3:
                System.out.println("The GCD of given numbers is: "+gcd);
                break;
            case 4:
                coprime(gcd);
                System.out.println("The GCD of given numbers is: "+gcd);
                lcm(a,b);
                break;
            case 5:
                    break;
            default:
                System.out.println("Choose the correct option...");
        }
        sc.close();
    }
>>>>>>> 0542273364123c5f1e3b3c96fbc591ff734748c9
}