class Animal{
    String color;

    Animal(){
        System.out.println("This is a Animal");
    }
}

class dog extends Animal{
    dog(){
        super();
        System.out.println("This is a Dog");
    }
}

public class practice{
    public static void main(String[] args) {
        dog d = new dog();
    }
}