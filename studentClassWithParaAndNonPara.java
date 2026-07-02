class Student{
    String roll;
    String name;

    Student(){
        roll = "Not assigned";
        name = "Unknown";
    }

    Student(String roll, String name){
        this.roll = roll;
        this.name = name;
    }
    void display(){
        System.out.println("Roll: " + roll);
        System.out.println("Name: " + name);
    }
}

class test{
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("101", "Jayanta");

        System.out.println("Student 1 details: ");
        s1.display();

        System.out.println("Student 2 details: ");
        s2.display();
    }
}