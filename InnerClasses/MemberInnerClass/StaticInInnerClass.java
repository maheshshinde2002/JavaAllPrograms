package InnerClasses.MemberInnerClass;

class P {
    String name = "Ricky";

    class R {
        String name = "John";
        static final String C = "HMM"; // ✅ static final constant allowed

        public void msg() {
            System.out.println("Welcome you.");
            System.out.println(P.this.name); // Outer class P's name
            System.out.println(this.name);   // Current class R's name
            System.out.println(C);           // Access constant
        }
    }

    public  static void main(String[] args) {
        P p = new P();        // Outer class object
        P.R r = p.new R();    // Inner class object
        r.msg();              // Call method of inner class
        System.out.println(r.name); // Access inner class's instance variable
    }
}
