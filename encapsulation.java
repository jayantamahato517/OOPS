class Student{
    private int marks;

    public void setmarks(int m){
        marks = m;
    }
    public int getmarks(){
        return marks;
    }
}

public class encapsulation{
    public static void main(String[] args){
        Student s1 = new Student();
        s1.setmarks(90);
        System.out.println("Marks: " + s1.getmarks());
    }
}