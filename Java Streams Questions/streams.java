
import java.util.*;
import java.util.stream.*;
import java.util.function.*;

class Main {
    public static void main(String[] args) {
        List<Integer> ls= new ArrayList<>(List.of(1,2,3,10,6,3));
       

        //second highest salary/num
        // Optional<Integer> ans = ls.stream()
        //                   .sorted(Comparator.reverseOrder())
        //                   .skip(1)
        //                   .findFirst();
        
        // System.out.println(ans.orElse(null));

        // partition even and odd nums
        // Map<Boolean, List<Integer>> ans = ls.stream()
        //                   .collect(Collectors.partitioningBy(n -> n%2 == 0));
        
        // System.out.println(ans.get(true));
        // System.out.println(ans.get(false));

        // create a freq map
        // Map<Integer,Long> ans = ls.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        
        // System.out.println(ans);

        // Print highest  frequency number
        // Optional<Integer> ans = ls.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
        //     .entrySet()
        //     .stream()
        //     .sorted(Map.Entry.<Integer,Long>comparingByValue().reversed())
        //     .findFirst()//Gives first entry with largest freq of map
        //     .map(Map.Entry :: getKey);//enters its 1 entry and gives key of it
        
        // System.out.println(ans.orElse(null));
    }
}
