package OOP;

abstract class Car
{
    public abstract void drive();
    public abstract void fly();
    public void playMusic()
    {
        System.out.println("PLay music");
    }
}
abstract class WagonR extends Car
{
    @Override
    public void drive()
    {
        System.out.println("WagonR driving");
    }
}
class UpdatedWagonR extends WagonR // concrete class
{
    public void fly()
    {
        System.out.println("WagonR is flying");
    }
}
public class AbstractKeyword {
    public static void main(String[] args) {

        Car obj = new UpdatedWagonR();
        obj.drive();
        obj.playMusic();
        obj.fly();
    }
}
