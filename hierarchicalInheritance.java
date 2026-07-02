class Animal{
    void eat(){
        System.out.println("Animal eating");
    }
}

class dog extends Animal{
    void bark(){
        System.out.println("Dog braking");
    }
}

class cat extends Animal{
    void sound(){
        System.out.println("Cat Meows");
    }
}
public class hierarchicalInheritance {
    public static void main(String[] args){
        dog d = new dog();
        System.out.println("Dog object: ");
        d.eat();
        d.bark();

        System.out.println();


        cat c = new cat();
        System.out.println("Cat object: ");
        c.eat();
        c.sound();
    }
}
