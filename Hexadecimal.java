import java.util.*;
public class Hexadecimal {

    //function to convert given decimal number to hexadecimal without using array
    public static void hexa(int dec){
        int temp=dec;
        String hex="";
        while(temp>0){
            int rem=temp%16;
            if(rem<10){
                hex=rem+hex;
            }else if(rem==10){
                hex="A"+hex;
            }else if(rem==11){
                hex="B"+hex;
            }else if(rem==12){
                hex="C"+hex;
            }else if(rem==13){
                hex="D"+hex;
            }else if(rem==14){
                hex="E"+hex;
            }else if(rem==15){
                hex="F"+hex;
            }else{
                hex="0";
            }
            temp/=16;
        }
        System.out.println("Hexadecimal equivalent of given number: "+hex);
    }

    //function to convert decimal to hexadecimal using array
    public static void hexaArray(int dec){
        String hexArr[] = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "A", "B", "C", "D", "E", "F"};
        int temp=dec;
        String hex="";
        while(temp>0){
            int rem=temp%16;
            hex=hexArr[rem]+hex;
            temp/=16;
        }
        System.out.println("Hexadecimal equivalent of given decimal number: "+hex);
    }

    //function to convert decimal into hexadecimal number using character
    public static void hexaChar(int dec){
        int temp=dec;
        String hex="";
        while(temp>0){
            int rem= temp%16;
            if(rem<10){
                hex=rem+hex;
            }else{
                hex=(char)(rem+55)+hex;
            }
            temp/=16;
        }
        System.out.println("Hexadecimal equivalent of given decimal number: "+hex);

    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);

        //take decimal number as input
        System.out.print("Enter a decimal number: ");
        int dec=sc.nextInt();
        System.out.print("1. Conversion without array.\n2. Conversion using array.\n3. Conversion using char.\n4. For all four. : ");
        int ch=sc.nextInt();

        switch(ch){
            case 1:
                hexa(dec);
                break;
            case 2:
                hexaArray(dec);
                break;
            case 3:
                hexaChar(dec);
                break;
            case 4:
                hexa(dec);
                hexaArray(dec);
                hexaChar(dec);
                break;
            default:
                System.out.println("Chose the correct option.");
        }

        sc.close();
    }
}
