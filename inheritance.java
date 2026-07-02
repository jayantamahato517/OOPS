class Animal{
    void eat(){
        System.out.println("Animal eating");
    }
}

class Dog extends Animal{
    void sound(){
        System.out.println("Dogs barks");
    }
}
public class inheritance {
    public static void main(String args[]){
        Dog d = new Dog();
        d.eat();
        d.sound();
    }
}
