import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Sets {
    //Set<Double>salary = new HashSet<>();
    //Set<Double>salary = new LinkedHashSet<>();
    Set<Double>salary = new TreeSet<>();
    public void setMethods()
    {
        salary.add(10000.00);
        salary.add(20000.00);
        salary.add(30000.00);
        salary.add(40000.00);
        salary.add(50000.00);
        for (Double d:salary)
        {
            System.out.println(d);
        }

    }

    public static void main(String[] args) {
        Sets st = new Sets();
        st.setMethods();
    }
}
