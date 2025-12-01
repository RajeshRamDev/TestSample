public class StringTest {
    String name= "Godzilla Monsters";
    public void stringTest()
    {
        System.out.println(name.charAt(5));
        for(int i=0;i<name.length();i++)
        {
            System.out.print(name.charAt(i));
        }
    }
    public void reverseString()
    {
        for(int i=name.length()-1;i>=0;i--)
        {
            System.out.print(name.charAt(i));
        }
    }

    public static void main(String[] args) {
        StringTest st = new StringTest();
        StringTest rs = new StringTest();
        st.stringTest();
        rs.reverseString();
        System.out.println();
    }
}
