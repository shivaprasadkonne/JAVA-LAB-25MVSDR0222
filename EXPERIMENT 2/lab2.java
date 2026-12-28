
class Student {
    String name;
    int id;
    String branch;

    Student(String n, int i, String b) {
        name = n;
        id = i;
        branch = b;
    }

    void display() {
        System.out.println("Student name: " + name);
        System.out.println("Student id: " + id);
        System.out.println("Student branch: " + branch);
        System.out.println("-----------------------");
    }

    public static void main(String[] args) {
        Student s1 = new Student("Shiva", 12, "CSD");
        Student s2 = new Student("Mani", 11, "CSE");
        Student s3 = new Student("Shi", 10, "CD");

        s1.display();
        s2.display();
        s3.display();
    }
}
