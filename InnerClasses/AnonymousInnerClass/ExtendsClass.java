package InnerClasses.AnonymousInnerClass;


     class Taste {

        // Parent class Fruits
        static class Fruits {
            public void mango() {
                System.out.println("Sweet");
            }

            // Assume 9 more methods are here...
            public void apple() {
                System.out.println("Red Apple");
            }
        }

        public static void main(String[] args) {

            // Using Anonymous Inner Class that extends Fruits
            Fruits f = new Fruits() {
                @Override
                public void mango() {
                    System.out.println("Sour"); // Temporary override
                }
            }; // Semicolon is important here

            // Calling overridden method
            f.mango(); // Output: Sour

            // Creating normal Fruits object (original behavior)
            Fruits f1 = new Fruits();
            f1.mango(); // Output: Sweet

            // Other methods remain unchanged
            f.apple();   // Output: Red Apple
            f1.apple();  // Output: Red Apple
        }
    }

