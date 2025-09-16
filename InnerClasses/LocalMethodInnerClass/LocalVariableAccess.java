package InnerClasses.LocalMethodInnerClass;
 class AccessingLocalVar
    {
        public void m1()
        {
             int x = 20; // local variable of m1().
            class InnerClass
            {
                public void printSum(){
                    System.out.println(x);
                }
            }
            InnerClass ic = new InnerClass();
            ic.printSum();
        }
        public static void main(String[] args) {
            // Create an object of the outer class.
            AccessingLocalVar av = new AccessingLocalVar();
            av.m1();
        }
    }

// Why it works without final now
// In Java 7 and earlier:
// Local variables accessed by an inner class must be declared final.
// In Java 8 and later:
// If a local variable is not modified after initialization, the compiler treats it as effectively final, so final keyword becomes optional.
// In your code java
// Copy
// int x = 20; // effectively final
// You never change x after assigning it.
//         So, even without writing final, the compiler considers it final internally
