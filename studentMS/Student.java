class Student {
    int id;
    String name;
    int rollNo;
    double marks;

    Student(int id, String name, int rollNo, double marks) {
        this.id = id;
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    void display() {
        System.out.println(
            "ID: " + id +
            " Name: " + name +
            " Roll No: " + rollNo +
            " Marks: " + marks
        );
    }
}