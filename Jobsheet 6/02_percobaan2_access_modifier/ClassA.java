public class ClassA {
    // PERBAIKAN: private -> protected agar bisa diakses subclass (ClassB)
    protected int x;
    protected int y;

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void getNilai() {
        System.out.println("nilai x:" + x);
        System.out.println("nilai y:" + y);
    }
}
