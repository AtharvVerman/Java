// a) For input of 1, check whether the number is prime or not
// b) For input of 3, find the factors of the number
// c) For input of 5, check the number is odd or even.
// d) For input of 7 generate the reverse of the number

import java.util.*;
class Menu{
    public static void checkPrime(int num){
        boolean prime=true;

                for(int i=2; i<num/2; i++){
                    if(num%i==0){
                        prime=false;
                        break;
                    }
                }
                if(prime==true){
                    System.out.println("The number is a prime number.");
                }else{
                    System.out.println("The number is not a prime number.");
                }
                return;
    }
    public static void findFactorial(int num){
        int fact=1;
                for(int i=1; i<=num; i++){
                    fact*=i;
                }
                System.out.println("Factorial of given number: "+fact);
                return;
    }
    public static void checkEven_odd(int num){
        if(num%2==0){
                    System.out.println("The number is an even number.");
        }else{
            System.out.println("The number is an odd number.");
        }
        return;
    }
    public static void findReverse(int num){
        int rev=0;
        while(num!=0){
            int rem=num%10;
            rev=rev*10+rem;
            num/=10;
        }
        System.out.println("The reverse of the given number is "+rev);
        return;
    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num=  sc.nextInt();

        System.out.println("Choose the required function.");
        System.out.println("1. Check prime.\n2. Find factorial.\n3. Check Even/Odd.\n4. Generate reverse of the number.\n5. To perform all the task.");
        System.out.print(": ");
        int op= sc.nextInt();

        //Switch for option.
        switch (op){
            case 1:
                checkPrime(num);
                break;
            case 2:
                findFactorial(num);
                break;
            case 3:
                checkEven_odd(num);
                break;
            case 4:
                findReverse(num);
                break;
            case 5:
                checkPrime(num);
                findFactorial(num);   
                checkEven_odd(num);
                findReverse(num);
                break;
            default:
                System.out.println("Please choose correct option.");
        }
        sc.close();
    }
}