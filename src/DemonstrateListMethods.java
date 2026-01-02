import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

public class DemonstrateListMethods {
    public static void main(String[] args) {
        List<Integer> nums = new LinkedList<>();
        System.out.println("Adding Numbers to List");
        nums.add(100);
        nums.add(200);
        nums.add(300);
        nums.add(400);
        nums.add(500);
        System.out.println(nums);
        System.out.println("Using Enhanced For loop");
        for (int n: nums)
            System.out.println(n);
        System.out.println("Using Conventional For loop");
        for (int i = 0; i <nums.size() ; i++) {
            System.out.println(nums.get(i));
        }
        System.out.println("Accessing Elements");
        System.out.println("First Element: "+nums.getFirst());
        System.out.println("Last Element: "+nums.getLast());
        System.out.println("Element at Index 3: "+nums.get(3));
        System.out.println("Searching Elements");
        System.out.println("Does the list contain 300? "+nums.contains(300));
        System.out.println("Index of 400 is: "+nums.indexOf(400));
        System.out.println("Is the list empty? "+nums.isEmpty());
        System.out.println("Modifying the List");
        nums.set(1,150);
        System.out.println("After setting index 1 as 150: "+nums);
        nums.add(2,250);
        System.out.println("After adding index 2 as 250: "+nums);
        nums.remove(4);
        System.out.println("After removing value at index 4: "+nums);
        System.out.println("Ascending Order");
        nums.sort(Comparator.naturalOrder());
        System.out.println(nums);
        System.out.println("Descending order");
        nums.sort(Comparator.reverseOrder());
        System.out.println(nums);


    }
}
