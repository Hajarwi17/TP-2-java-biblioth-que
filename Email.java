import java.util.Objects ;

public class Email {
 
    private final String e;
    public   Email (String e){
        this.e=e;

    }
    public String getEmail(){
        return e;
    }
    @Override
    public int hashCode()
    {
        return e.hashCode();
    }
    @Override
    public String toString (){
        return "l'email est "+e;
    }

}
