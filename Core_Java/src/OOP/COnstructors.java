package OOP;

class Human
{
    int age;
    String name;

    // default constructor

    public Human()
    {
        System.out.println("In constructor");
    }

    public Human(int age , String name)
    {
        this.age = age;
        this.name = name;
    }

    public Human(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

public class COnstructors {
    public static void main(String[] args) {
        Human h = new Human();
        Human h1 = new Human(18 , "PRATHMESH");

    }
}
