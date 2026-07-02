interface Animal{
    void eat();
}

interface dog{
    void sound();
}

class cat implements Animal, dog{
    public void eat(){
        System.out.println("Animal eating");
    }
    public void sound(){
        System.out.println("Dog barking");
    }
}
public class multipleInheritance {
    public static void main(String[] args){
        cat c = new cat();
        c.eat();
        c.sound();
    }
}
