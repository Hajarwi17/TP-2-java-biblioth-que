import java.util.Objects ;
public class Book{
    private final Isbn isbn;
    private final   String title ;
    private  final  String author ;
    private  final  int publicationyear;

public Book(Isbn isb , String t, String au , int a){
    this.isbn=isb;
    this.title=t;
    this.author=au;
    this.publicationyear=a;
}
    public Isbn getIsbn(){

    
        return isbn;}

    
public String getTitle(){
        return title;
        
    }
    public String getAuthor(){
        return author;
        
    }
    public int getPublicationyear(){
        return  publicationyear;
        
    }
    @Override
    public int hashCode(){
        return Objects.hash(isbn);

    }
    @Override 
    public String toString(){
        return.format("%s %s %d", title, author , publicationyear);
    }
}

