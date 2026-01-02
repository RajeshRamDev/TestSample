import java.util.ArrayList;
import java.util.List;

public class Lists {
    List<String>nameList = new ArrayList<>();
    public void listIteration()
    {
        nameList.add("Batman");
        nameList.add("Superman");
        nameList.add("Robin");
        System.out.println(nameList);
        System.out.println("Using enhanced for loop");
        for(String s: nameList)
        {
            System.out.println(s);
        }
    }

    public static void main(String[] args) {
        Lists li = new Lists();
        li.listIteration();
    }
}
