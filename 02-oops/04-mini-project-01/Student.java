public class Student {

    private String studentName;
    private int studentRollNo;
    private double studentMarks;

    // setters 

    public void setStudentName(String name){
        this.studentName = name;
    }
    public void setStudentMarks(double marks){
        if(marks < 0 || marks > 100){
            System.out.println("Invalid Marks ");
            return ; 
        }

        this.studentMarks = marks;
    }

    // getters 
    public String getStudentName(){
        return this.studentName;
    }
    public int getStudentRollNo(){
        return  this.studentRollNo;
    }
    public double getStudentMarks(){
        return this.studentMarks;
    }

    //constructor 

    public Student(String name , int roll , double marks){
        setStudentMarks(marks);
        setStudentName(name);

        this.studentRollNo = roll;
    }

    public Character calculateGrade(){
        double mrks = getStudentMarks();

        if(mrks >= 90 ){
            return 'A';
        }
        else if(mrks < 90 && mrks >= 75){
            return 'B';
        }
        else if(mrks < 75 && mrks >= 60){
            return 'C';
        }
        else if(mrks < 60 && mrks >= 45){
            return 'D';
        }
        else{
            return 'F';
        }
    }

    public void displayDetails(){
        System.out.println("Name : " + this.getStudentName());
        System.out.println("Roll : " + this.getStudentRollNo());
        System.out.println("Marks : " + this.getStudentMarks());
        System.out.println("Grade : " + this.calculateGrade());
        System.out.println();
    }


}