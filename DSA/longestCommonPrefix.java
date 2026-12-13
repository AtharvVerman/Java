package DSA;
// import java.util.*;

public class longestCommonPrefix {
    public static String prefix(String arr[]){
        String str="";
        String st= arr[0];
        for(int i=1; i<st.length(); i++){
            char ch=st.charAt(i);
            for(int j=0; j<arr.length; j++){
                if(j<=arr[i].length()|| arr[i].charAt(j)!=ch){
                    return str;
                }
            }
            str+=ch;
        }
        return str;
    }
    public static void main(String args[]){
        String sr[]={"flower", "flow", "flight"};
        String pr=prefix(sr);
        System.out.println("The longest common strig: "+pr);
    }
}
