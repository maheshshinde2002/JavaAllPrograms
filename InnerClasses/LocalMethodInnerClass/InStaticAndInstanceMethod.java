package InnerClasses.LocalMethodInnerClass;


class OuterClassCombined {

        int x = 10;             // Instance variable
        static int y = 20;      // Static variable

        // Static method in outer class
        static void m3() {
            System.out.println("I am in OuterClassCombined static method");
        }

        // 1️⃣ Instance method with method-local inner class
        public void instanceMethod() {
            System.out.println("--- Inside instance method ---");

            class InnerClassInInstance {
                public void m2() {
                    // ✅ Can access instance members
                    System.out.println("Value of x: " + x);
                    // ✅ Can access static members
                    System.out.println("Value of y: " + y);
                    // ✅ Can call static method
                    m3();
                }
            }

            InnerClassInInstance ic = new InnerClassInInstance();
            ic.m2();
        }

        // 2️⃣ Static method with method-local inner class
        public static void staticMethod() {
            System.out.println("--- Inside static method ---");

            class InnerClassInStatic {
                public void m2() {
                    // ❌ System.out.println("Value of x: " + x); // ERROR: cannot access non-static variable
                    // ✅ Can access static members
                    System.out.println("Value of y: " + y);
                    // ✅ Can call static method
                    m3();
                }
            }

            InnerClassInStatic ic = new InnerClassInStatic();
            ic.m2();
        }

        public static void main(String[] args) {
            OuterClassCombined obj = new OuterClassCombined();

            // Call instance method example
            obj.instanceMethod();

            // Call static method example
            OuterClassCombined.staticMethod();
        }
    }

//
//What this shows
//Instance method inner class can access both instance (x) and static (y) members.
//Static method inner class can only access static (y) members and static methods (m3()).
//Attempting to access x in the static method would cause:
//vbnetCopy
//Edit
//error: non-static variable x cannot be referenced from a static context
//
