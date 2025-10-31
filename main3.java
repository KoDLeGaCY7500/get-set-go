class Student{
    private String name;
    private int age;
    private String grade;

    public void setName(String n) {
        name=n;
    }
    public void setAge(int a) {
        age=a;
    }
    public void setGrade(String g) {
        grade=g;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public String getGrade() {
        return grade;
    }
}
public class main3 {
    public static void main(String[] args) {
        Student s1=new Student();
        s1.setName("Arik");
        s1.setAge(19);
        s1.setGrade("XII");

        System.out.println("Student Details: ");
        System.out.println("Name: "+s1.getName());
        System.out.println("Age: "+s1.getAge());
        System.out.println("Grade: "+s1.getGrade());
    }
}
