// VariableScopeDemo - Show local, block and loop-variable scope

package basics.structure;

public class VariableScopeDemo {
    public static void main(String[] args) {
        int local = 10;                 // can be used everywhere below

        {
            int blockVar = 20;          // can be used only inside this block
            System.out.println("local variable: "+ local);
            System.out.println("block variable: "+ blockVar);
        }
        // blockVar is gone here

        System.out.println("loop variable");
        for (int i = 0; i < 3; i++) {   // i can be used only inside the loop
            System.out.println(i);
        }
        // i is gone here

        System.out.println("local variable = " + local);
    }
}

// Output
// local variable: 10
// block variable: 20
// loop variable
// 0
// 1
// 2
// local variable = 10
