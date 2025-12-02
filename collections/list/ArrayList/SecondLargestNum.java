package collections.list.ArrayList;

public class SecondLargestNum {
    public static void main(String[] args){
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
       int[] arr = {10, 5, 8, 19, 20};

       for(int i : arr){
            if(i>first){
                second = first;
                first = i;
            }
            else if(i>second && i!=first){
                second = i;
            }
       }

       System.out.println("2nd largest is :" + second);
    }
}
