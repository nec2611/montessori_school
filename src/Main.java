class Student{
    private String name;
    private int age;

    Student(String name, int age){
        this.name = name;
        this.age = age;
    }
    // for the above constrctor the right hand side 'name' and the name in constructor brakcets (string 'name') has to be same
    // The right side must match the parameter in the brackets, because that's where the value comes from.
// The left side (this.name) must match the field, because that's where the value goes.
    String getName(){
        return name;
    }
    int getAge(){
        return age;
    }
    void setAge(int age){
        if(age > 0){
            this.age = age;
        }
    }
}

public class Main {
    public static void main(String[]args){
        Student s1 = new Student("Anu", 3);
        System.out.println("The girl name is " + s1.getName() + " and age is " + s1.getAge());
        Student s2 = new Student("Ravi", 4);
        System.out.println("The boy name is " + s2.getName() + " and his age is " + s2.getAge());
        s1.setAge(4);
        System.out.println("The girl name is " + s1.getName() + " and age is " + s1.getAge());
        s1.setAge(-50);
        System.out.println("The girl name is " + s1.getName() + " and age is " + s1.getAge());

    }
    
}