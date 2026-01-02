import java.util.ArrayList;
import java.util.List;

public class IntegerList {
    List<Integer>nums = new ArrayList<>();
    public void listIteration()
    {
        nums.add(100);
        nums.add(200);
        nums.add(300);
        nums.add(400);
        nums.add(500);
        for(int i=0;i<nums.size();i++)
        {
            System.out.println(nums.get(i));
        }
        System.out.println("Reverse List");
        for(int i=nums.size()-1;i>=0;i--)
        {
            System.out.println(nums.get(i));
        }
        System.out.println("Reverse list using reversed");
        System.out.println(nums.reversed());


    }

    public static void main(String[] args) {
        IntegerList il = new IntegerList();
        il.listIteration();
    }
}
