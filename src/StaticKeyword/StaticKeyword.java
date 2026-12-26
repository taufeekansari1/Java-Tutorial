package StaticKeyword;

public class StaticKeyword {
    public static void main(String[] args) {
        Student s1 = new Student("Taufeek", 25, 20);
        Student s2 = new Student("Ansari", 23, 32);

//        Student.college = "Rkgit";

        System.out.println(s1.name + " , " + s1.age + " , " + s1.rollNumber + " , " + Student.college);
        System.out.println(s2.name + " , " + s2.age + " , " + s2.rollNumber + " , " + Student.college);
    }
}

class Student {
    String name;
    int age;
    int rollNumber;
    static String college = "RKGIT";

    Student(String name, int age, int rollNumber) {
        this.name = name;
        this.age = age;
        this.rollNumber = rollNumber;
    }
}




