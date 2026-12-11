package OOP;
class Computer
{
    public void playMusic()
    {
        System.out.println("Playing Music");
    }
    public String getMeAPen(int cost)
    {
        if(cost >= 10) return "Pen";
        return "Nothing";
    }
}
public class Methods {
    public static void main(String[] args)
    {
        Computer obj = new Computer();
        obj.playMusic();

        String str = obj.getMeAPen(9);
        System.out.println(str);
    }
}
