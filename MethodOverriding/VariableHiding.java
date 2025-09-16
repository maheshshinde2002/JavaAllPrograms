package MethodOverriding;

         public class VariableHiding
        {
            String x = "Hello";
        }
         class BB extends VariableHiding
        {
            // Hiding super class's variable `x` by defining a variable in a subclass with the same name.
            String x = "Hi";

            void display()
            {
                System.out.println(x);
                // If you still want to access variable x from the superclass, you can access by using `super.x`
                System.out.println(super.x);
            }
            public static void main(String[] args)
            {
                BB b = new BB();
                b.display();
                System.out.println(b.x);  //Hi
                VariableHiding v = new VariableHiding();
                System.out.println(v.x);  //Helllo
                 VariableHiding t =new BB();
                System.out.println(t.x);//Hello//BUT variable access is determined by reference type, not object type.
            }
        }
//         When an instance variable in a child class has the same name as an instance variable in a parent class,
//         the instance variable is chosen from the reference type.
