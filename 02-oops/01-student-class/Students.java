public class Students {
    String studentName; 
    int studentRollNo;
    double studentMarks;

    public Students(String name, int roll , double marks){
        this.studentName = name;
        this.studentMarks = marks;
        this.studentRollNo = roll;
    }

    public void displayDetails(){
        System.out.println("Name  : " + this.studentName );
        System.out.println("Roll No : " + this.studentRollNo);
        System.out.println("Marks : " + this.studentMarks);
    }
}
