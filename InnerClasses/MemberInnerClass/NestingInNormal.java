package InnerClasses.MemberInnerClass;

class M{
    String name = "Ricky";

    class R {
        String name = "John";
        static int  C = 6; // Allowed: static final constant

        public void msg() {
            System.out.println("Welcome you.");
            System.out.println(M.this.name); // Outer class P's variable
            System.out.println(this.name);   // Inner class R's variable
            System.out.println(C);           // Static final constant
        }
    }

    public static void main(String[] args) {
        M p = new M();       // Create outer object
        M.R r = p.new R();   // Create inner object
        r.msg();
        System.out.println(r.name);
    }
}

/*is compiling without error because your current Java compiler is more lenient than the older JLS rule you might have read about.
Here’s what’s going on:
        📜 The Rule in the Java Language Specification
In a non-static member inner class:
Before Java 16 → only static final constants were allowed.
Since Java 16 (JEP 395) → the restriction was relaxed, and static members are allowed, as long as they behave like in a top-level class.*/
