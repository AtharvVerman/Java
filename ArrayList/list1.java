import java.util.*;
class ArrayLists{
    public static void main(String args[]){
        ArrayList<Integer> list= new ArrayList<Integer>();
        list.add(0);
        list.add(1);
        list.add(2);
        list.add(2);
        System.out.println(list);
        
        int element= list.get(1);
        System.out.println(element);
        
        
        list.add(0, 3);
        System.out.println(list);
        
        list.add(3, 8);
        System.out.println(list);
        
        
        list.set(0, 5);
        System.out.println(list);
        
        
        list.remove(4);
        System.out.println(list);


        int size= list.size();
        System.out.println(size);

        for(int i=0; i<list.size(); i++){
            System.out.print(list.get(i)+" ");
        }
        System.out.println();

        Collections.sort(list);

        System.out.println(list);
    }
}