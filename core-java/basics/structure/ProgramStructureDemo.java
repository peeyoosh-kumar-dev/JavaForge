package basics.structure;

// ProgramStructureDemo - Write a class with main, a method outside main, and call it

public class ProgramStructureDemo {
    public static void main(String[] args) {
        displayMessage();
        greet("Peeyoosh");
    }

    private static void displayMessage() {
        System.out.println("Hello World!");
    }

    private static void greet(String name) {
        System.out.println("I am " + name + ".");
    }
}

// Output
// Hello World!
// I am Peeyoosh.