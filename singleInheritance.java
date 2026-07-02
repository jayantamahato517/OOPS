class Animal{
    void eat(){
        System.out.println("Animal eating");
    }
}

class dog extends Animal{
    void sleep(){
        System.out.println("Dog is sleeping");
    }
}

public class singleInheritance {
    public static void main(String[] args){
        dog d = new dog();
        d.eat();
        d.sleep();
    }
}
