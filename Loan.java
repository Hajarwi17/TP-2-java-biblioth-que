
import java.util.Objects;
import java.time.LocalDate;
public class Loan{
    private final  Book book ;
    private final Member member ;
    public Loan (Book b , Member m){
    this.book=b;
    this.member=m;}
    public Book getBook(){
        return book;

    }

    public Member getMember(){
        return member;

    }
    @Override 
    public String toString(){
        return book + "est emprunte par :"+member;

    }
    @Override
    public int hashCode(){
        return Objects.hash(book, member);
    }


   
}