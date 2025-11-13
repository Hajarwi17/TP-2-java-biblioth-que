
import java.util.Objects ;
public class Isbn {
    private final String n ;
    public Isbn(String n){
        this.n=n;

    }
    public String getNum(){
        return n;
    }
    @Override
    public int hashCode()
    {
        return n.hashCode();
    }
     @Override
    public String toString (){
        return "l'ISBN est" +n;
    }

}