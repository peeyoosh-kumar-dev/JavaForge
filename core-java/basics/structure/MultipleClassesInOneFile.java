package basics.structure;

// MultipleClassesInOneFile - Put two classes in one file and run the one with main

public class MultipleClassesInOneFile {
    public static void main(String[] args) {
        Helper.sayThanks();

        Helper helper = new Helper();
        helper.sayWelcome();
    }
}

class Helper {
    static void sayThanks() {
        System.out.println("Thanks.");
    }

    void sayWelcome() {
        System.out.println("Welcome to JavaForge.");
    }
}

// Output
// Thanks.
// Welcome to JavaForge.