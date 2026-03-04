interface flyable {
    void fly();  //abstract methods
    default void walk(){
        System.out.println("Walking...");
    }  
}
interface swimmable {
    void swim(); //abstract methods
}
class Duck implements flyable, swimmable{
    public void fly(){
        System.out.println("Duck is flying");
    }
    public void swim(){
        System.out.println("Duck is swimming");
    }
}

public class Main2{
    public static void main(String[] args) {
        Duck d=new Duck();
        d.fly();
        d.swim();
        d.walk();
    }
}