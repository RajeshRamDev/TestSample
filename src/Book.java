public class Book {
    String title, author; long isbn;
    public Book(String title, String author,long isbn)
    {
        this.title = title;
        this.author = author;
        this.isbn =isbn;
        System.out.println(title);
        System.out.println(author);
        System.out.println(isbn);
    }
    public void toString(String title,String author,long isbn)
    {
        System.out.println("Title of the book:"+title);
        System.out.println("Author of the book: "+author);
        System.out.println("ISBN: "+isbn);
    }

    public static void main(String[] args) {
        Book bk = new Book("Head First Java","Bert Brates and Kathy Sierra",92511);
        bk.toString("Head First Java","Bert Brates and Kathy Sierra",92511);


    }

}
