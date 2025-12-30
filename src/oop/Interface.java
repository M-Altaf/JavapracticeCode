public interface Animal {

 public void  eat();

 public void sleep();
 default void walk(){
     System.out.println("defult mathod");
 }


}
public class Cat implements Animal{
    @Override
    public void eat() {
        System.out.println("cat are eating");

    }

    @Override
    public void sleep() {
        System.out.println("cat are sleeping ");
    }
}
public  void main (String[] args){
    Cat cat1 = new Cat();
    cat1.eat();
    cat1.sleep();
    cat1.walk();

}