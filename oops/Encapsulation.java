class Student{
    private int age;

    public void setage(int a){
        age = a;
    }
    public int getage(){
        return age;
    }
}

public class Encapsulation {

    public static void main(String[] args) {
        Student s = new Student();
        s.setage(20);
        System.out.println("your age is : " + s.getage());

    }
}


//Encapsulation is the one of the imp concept in oops.
//Wrapping variables and methods in single unit(class)
//and restrecring using priavte access modifiers and getters/setters

// class Encapsulation{
//     public static void main(String[]args){
//         Student s = new Student();
//         s.setNameandAge("Balu",21);
//         System.out.println(s.getNameandAge());
//     }
// }

// class Student{
//     private String name;
//     private int age;
//     public void setNameandAge(String studentName, int studentAge){
//         name = studentName;
//         age = studentAge;
//     }
//     public String getNameandAge(){
//         return "My name is " + name + " and my age is " + age;
//     }
// }
