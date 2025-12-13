package module_7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class arrayclass_collectionclass {

    public static void main(String[] args) {

        int[] arr = new int[]{3, 2, 1, 5, 6};

        Arrays.sort(arr);   // correct sorting
        
        Arrays.fill(arr, 12);

        System.out.println(Arrays.toString(arr)); // correct printing
    
        
        List<Integer> list = new ArrayList<>();
        list.add(34);
        list.add(45);
        list.add(32);
        list.add(12);
        list.add(11);
        
        System.out.println("min element "+ Collections.min(list));
        System.out.println("max element "+ Collections.max(list));
        System.out.println(Collections.frequency(list, 11));
        Collections.sort(list,Comparator.reverseOrder());
        System.out.println(list);
    }
}
