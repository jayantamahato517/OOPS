abstract class Animal{
    abstract void sound();

    void sleep(){
        System.out.println("Animal is sleeping");
    }
}

class dog extends Animal{
    void sound(){
        System.out.println("Dog braks");
    }
}

class main{
    public static void main(String[] args){
        dog d = new dog();
        d.sound();
        d.sleep();
    }
}