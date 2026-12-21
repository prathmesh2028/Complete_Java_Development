package Basic;

abstract class Z
{
    public abstract void show();
}

public class AnnonymousInnerClass {
    public static void main(String[] args) {
        Z obj = new Z() {
            public void show() {
                System.out.println("In Q show");
            }
        };
        obj.show();
    }
}
