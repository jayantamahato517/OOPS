class Animal{
    void eat(){
        System.out.println("Eating");
    }
}
interface pet{
    void play();
}

class dog extends Animal implements pet{
    public void play(){
        System.out.println("Playing");
    }
}
public class hybridInheritance {
    public static void main(String [] args){
        dog d = new dog();
        d.eat();
        d.play();
    }
}
