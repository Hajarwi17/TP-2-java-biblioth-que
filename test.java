public class test {
    public void main (String[] args)
{

    Isbn isbn=new Isbn("2223");
    Email email=new Email("hajar@amil.com");
    Book book=new Book(isbn ,"ar","Hajar",2008);
    Member member=new Member( 233,"hajar", email);
    Loan loan=new Loan(book , member );
    System.out.println(book);
    System.out.println(member);
    System.out.println(loan);
}}
