

import java.util.Objects;



public class Member{
     public  final Email email;
  private final int id;
  
private Email e;
private final String fullname;
public Member(int i , String name , Email e){
    this.id=i;
    this.email=e;
    this.fullname=name;

}
public int getId(){
    return id;

}
public String  getFullname(){
    return fullname;

}

public Email getEmail(){
    return email;

}
@Override
public int hashCode(){
    return Objects.hash(id);
}
@Override
public String toString(){
    return String.format("%d %s %s", id , fullname ,email);
}

}





























