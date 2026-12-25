package Functions.Methods;

public class Function3 {
    public static void main() {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.name = "Taufeek";
        s1.age = 24;
        s1.rollNumber = 101;
        s1.college = "RKGIT";

        s2.name = "Ansari";
        s2.age = 25;
        s2.rollNumber = 102;
        s2.college = "RGPV";


        s1.markAttendance();
        s2.markAttendance();

        s1.print();
        s2.print();
    }
}


class Student {
    String name;
    int age;
    int rollNumber;
    String college;

    void markAttendance () {
        System.out.println("Attendance marked by " +name);
    }

    void print () {
        System.out.println(name + " , " + age + " , " + rollNumber + " , " + college);
    }
}