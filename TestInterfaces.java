interface animal{
    void sound();
}

class Dog implements animal{
    public void sound(){
        System.out.println("Dog barks");
    }
}
public class TestInterfaces{
    public static void main(String[] args) {
        Dog d = new Dog();
        d.sound();
    }
}