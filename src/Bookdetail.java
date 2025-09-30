class Book{
    String title;
    String Author;
    int Price;
    Book(){

    }
    Book(String title,String Author,int Price){
        this.title=title;
        this.Author=Author;
        this.Price=Price;
    }
    void BookDetails(){
        System.out.println("Title is:"+title);
        System.out.println("Author is:"+Author);
        System.out.println("Price is:"+Price);
    }
}
public class Bookdetail {
    public static void main(String[] args) {
        Book b1=new Book();
        Book b2=new Book("Dragon","Pradeep",100);
        b1.BookDetails();
        System.out.println();
        b2.BookDetails();
    }
}
