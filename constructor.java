//default constructor
class Student {
    String name;
    int roll;

    Student(){
        name = "Jayanta";
        roll= 101;
    }

    void display(){
        System.out.println("Name: " + name);
        System.out.println("Roll: " + roll);
    }
}
public class constructor{
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.display();
    }
}


//parameterized constructor
class Student1{
    String name;
    int roll;

    Student1(String name, int roll){
        this.name = name;
        this.roll = roll;
    }

    void display(){
        System.out.println("name : " + name);
        System.out.println("roll : " + roll);
    }
}

class constructor1{
    public static void main(String[] args) {
        Student1 s1 = new Student1("Jayanta", 101);
    }
}


//copy constructor

class Student2{
    String name;
    int roll;

    Student2(String name, int roll){
        this.name = name;
        this.roll = roll;
    }

    Student2(Student s){
        this.name = s.name;
        this.roll = s.roll;
    }
    void display(){
        System.out.println("Name : " + name);
        System.out.println("Roll : " + roll);
    }
}

class main{
    public static void main(String[] args){
        Student2 s1 = new Student2("Jayanta", 101);

        Student2 s2 = new Student2(s1);
        s2.display();
    }
}