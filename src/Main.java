import java.util.Scanner;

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
    void printDetails(){
        System.out.println("Name " + name + " age : " + age);
    }
}

public class Main {
    public static void main(String[]args){
        Student[] students = new Student[3];
        students[0] = new Student("Anu", 3);
        students[1]= new Student("Ravi", 4);
        students[2] = new Student("Kirthi", 3);
        students[2].setAge(4);
        for(int i=0; i < students.length; i++){
            System.out.println(students[i].getName() + " age is " + students[i].getAge());
        }
        students[2].printDetails();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name");
        String name = sc.nextLine();
        sc.close();

        boolean found = false;
        for(int i=0; i< students.length; i++){
            if(students[i].getName().equalsIgnoreCase(name)){
                System.out.println("Found " + name);
                found = true;
            }
        }
        if(!found){
            System.out.println("not found " + name);
        }

        // if i initializa an  array for 4  counts in new Student[] array but give only 3 student details and i run the for loop for getting all the student details, 
        // i will have null pointer exception as the data for student[3] is null

    }
    
}