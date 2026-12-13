public class Main {
    public static void main(String[] args) {
        // Creating object of Students class 

        Students std1 = new Students("Rahul", 1, 60);
        Students std2 = new Students("Daniel", 05, 55);

        std1.displayDetails();
        System.out.println();
        std2.displayDetails();
    }
}
