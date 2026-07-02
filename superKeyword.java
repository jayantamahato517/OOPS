class Animal{

    String color;
    Animal(){
        System.out.println("This is a Animal");
    }
}
class dog extends Animal{
    dog(){

        super();
        System.out.println("this is a dog");
    }
}
public class superKeyword{
    public static void main(String[] args) {
        dog d = new dog();
    }
}