package InnerClasses.LocalMethodInnerClass;

     class AllInOneExample {

        // Instance variable of outer class
        int instanceVar = 50;

        // Static variable of outer class
        static int staticVar = 100;

        public void m1() {
            // Local variable inside m1()
            int localVar = 25; // Must be effectively final to be accessed

            // Method-local inner class
            class InnerClass {
                public void sum(int x, int y) {
                    // Accessing:
                    // - instanceVar (instance variable of outer class)
                    // - staticVar (static variable of outer class)
                    // - localVar (local variable of the method)
                    System.out.println("Sum: " + (x + y + instanceVar + staticVar + localVar));
                }
            }

            // Create object of method-local inner class
            InnerClass ic = new InnerClass();

            // Call sum() multiple times with different arguments
            ic.sum(10, 20);
            ic.sum(5, 15);
            ic.sum(30, 40);
        }

        public static void main(String[] args) {
            AllInOneExample obj = new AllInOneExample();
            obj.m1();
        }
    }

//     How this works
//     instanceVar → Outer class instance variable
//     staticVar → Outer class static variable
//     localVar → Local variable of m1() (must be effectively final)
//     InnerClass → Method-local inner class declared inside m1()
//     sum() → Adds parameters x, y plus outer and local variables
