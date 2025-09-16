package InnerClasses.MemberInnerClass;

 class InnerClassDemo {

    // Outer class variables
    int outerVar = 10;
    protected int outerProt = 20;
    private int outerPriv = 30;
    static int outerStatic = 40;

    // ========== Member Inner Class ==========
    class MemberInner {
        int innerVar = 50;
        private int innerPriv = 60;

        public void show() {
            System.out.println("---- Inside MemberInner.show() ----");
            // Access outer class members (including private)
            System.out.println("OuterVar: " + outerVar);
            System.out.println("OuterProt: " + outerProt);
            System.out.println("OuterPriv: " + outerPriv);
            System.out.println("OuterStatic: " + outerStatic);
        }

        public void showShadowing() {
            int outerVar = 70; // Local variable
            System.out.println("Local outerVar: " + outerVar); // 70
            System.out.println("Inner's outerVar: " + this.innerVar); // 50
            System.out.println("Outer class outerVar: " + InnerClassDemo.this.outerVar); // 10
        }

        private void innerPrivateMethod() {
            System.out.println("Private method of MemberInner");
        }
    }

    // Instance area accessing inner class
    void instanceAccess() {
        System.out.println("---- Inside Outer instance method ----");
        MemberInner mi = new MemberInner();
        mi.show();
    }

    // Accessing private members of inner class from outer class
    void accessInnerPrivate() {
        MemberInner mi = new MemberInner();
        System.out.println("Inner class private var: " + mi.innerPriv);
        mi.innerPrivateMethod();
    }

    // ========== Main Method ==========
    public static void main(String[] args) {

        System.out.println("=== Static Area Access ===");
        InnerClassDemo outer = new InnerClassDemo();
        InnerClassDemo.MemberInner mi = outer.new MemberInner();
        mi.show();

        System.out.println("\n=== Instance Area Access ===");
        outer.instanceAccess();

        System.out.println("\n=== Access from Outside ===");
        InnerClassDemo.MemberInner mi2 = outer.new MemberInner();
        mi2.show();

        System.out.println("\n=== Access Inner & Outer Variables ===");
        mi.showShadowing();

        System.out.println("\n=== Access Private Members of Inner ===");
        outer.accessInnerPrivate();
    }
}
