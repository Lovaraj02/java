import java.util.ArrayList;
import java.util.HashSet;

public class Dupl {
    public static void main(String[] args) {

        int[] arr = {1, 2, 2, 3, 4, 1};
        ArrayList<Integer> list = new ArrayList<>();
        HashSet<Integer> seen = new HashSet<>();

        for (int i : arr) {
            if (seen.add(i)) {      // add() returns false if element already exists
                list.add(i);
            }
        }

        System.out.println(list);
    }
}


// import java.util.ArrayList;
// public class Dupl{
//     public static void main(String[] args){

//         int[] arr = {1,2,2,3,4,1};
//         ArrayList<Integer> list = new ArrayList<>();

//         for(int i : arr){   //n
//             if(!list.contains(i)){   //n
//                 list.add(i);
//             }    
//         }    
//         System.out.println(list);   //O(N^2)

//     }    
// }    

