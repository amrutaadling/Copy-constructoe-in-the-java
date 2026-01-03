public class copyConstructor {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Amruta";
        s1.RollNo = 201;
        s1.marks[0] = 98;
        s1.marks[1] = 90;
        s1.marks[2] = 88;

        Student s2 = new Student(s1);
        System.out.println(s2.RollNo+ " "+ s2.name);
        s1.marks[2] = 78;
        for (int i = 0; i<3; i++) {
            System.out.println(s2.marks[i]+ " ");
        }
    }
}

class Student {
    String name;
    int RollNo;
    int marks[];

    Student () {
        marks = new int[3];
        System.out.println("Constructor is called....");
    }

    // Shallow copy constructor 
    Student (Student s1) {
        this.name = s1.name;
        this.RollNo = s1.RollNo;
        this.marks = s1.marks;
    }

}
