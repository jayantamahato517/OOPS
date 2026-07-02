class Animal{
    void eat(){
        System.out.println("Animal eating");
    }
}

class dog extends Animal{
    void sleep(){
        System.out.println("Dog sleeping");
    }
}

class cat extends dog{
    void sound(){
        System.out.println("Cat Meows");
    }
}
public class multiLevelInheritance {
    public static void main(String[] args){
        cat d = new cat();
        d.eat();
        d.sleep();
        d.sound();
    }
}
