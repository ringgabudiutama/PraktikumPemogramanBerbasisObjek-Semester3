public class Child extends Parent {
    public int x = 10;

    public void Info(int x) {
        System.out.println("Nilai x sebagai parameter = " + x);
        System.out.println("Property x di class Child = " + this.x);
        System.out.println("Property x di class Parent = " + super.x);
    }
}
