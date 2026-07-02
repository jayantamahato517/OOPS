class Student{
    String name;
    int roll;
    int marks;


    //constructor 1
    Student(){
        name = "";
        roll = 0;
        marks = 0;
    }

    //constructor 2
    Student(String name, int roll, int marks){
        this.name = name;
        this.roll = roll;
        this.marks = marks;
    }

    // display method
    void display(){
        System.out.println("Name : " + name);
        System.out.println("Roll : " + roll);
        System.out.println("Marks : " + marks);
        System.out.println();
    }

    Student FindHighest(Student s){
        if(this.marks > s.marks)
            return this;
        else
            return s;
    }
}

public class constructorOverloading{
    public static void main(String[] args) {

        //creating objects
        Student s1 = new Student("Jayanta",101,98);
        Student s2 = new Student("Rahul", 102, 90);


        //calling display method
        System.out.println("Student 1 details : ");
        s1.display();

        System.out.println("Student 2 details : ");
        s2.display();

        Student tmp = s1.FindHighest(s2);

        System.out.println("Student with highest marks : ");
        tmp.display();

    }
}