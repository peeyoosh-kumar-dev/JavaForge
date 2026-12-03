// NamingConventionsDemo - Use correct names for classes, methods, variables and constants

package basics.structure;

public class NamingConventionsDemo {

    // Constant
    static final double PI_VALUE = 3.14159;

    public static void main(String[] args) {

        // Variables
        String studentName = "Aman";
        int studentAge = 20;

        // Method call
        displayStudentDetails(studentName, studentAge);

        System.out.println("PI = " + PI_VALUE);
    }

    // Method
    static void displayStudentDetails(String name, int age) {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

// Output
// Name: Aman
// Age: 20
// PI = 3.14159