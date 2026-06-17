class Iphone {
public static void Brand="Iphone";
    String name;
    int password;
    String gender;
    String  username;

public Iphone(String name,int password, String gender,String username){
    this.name=name;
    this.password=password;
    this.gender=gender;
    this.username=username;
}
public static void displaybrand(){
    System.out.println("brand: " + Brand);
}
 
public void displaydetails(){
    System.out.println("userId: " + this.username);
    System.out.println("password: " + this.password);
}

}

public class Mobile{
    public static void main(String[] args) {
        
    }
}
