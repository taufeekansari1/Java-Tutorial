
package Functions.Methods;

public class Constructor {
    public static void main(String[] args) {

        Student1 s1 = new Student1();
        Student1 s2 = new Student1("Taufeek");
        Student1 s3 = new Student1("Ansari", 24);
        Student1 s4 = new Student1("Mohd", 25, 101);
        Student1 s5 = new Student1("Mohd Taufeek", 26, 103, "RKGIT");


        System.out.println(s4.rollNum);

    }
}

class Student1 {
    String name;
    int age;
    int rollNum;
    String college;

    Student1() {
    }

    Student1(String name) {
        this.name = name;
    }

    Student1(String name, int age) {
        this.name = name;
        this.age = age;
    }

    Student1(String name, int age, int rollNum) {
        this.name = name;
        this.age = age;
        this.rollNum = rollNum;
    }

    Student1(String name, int age, int rollNum, String college) {
        this.name = name;
        this.age = age;
        this.rollNum = rollNum;
        this.college = college;
    }
}
