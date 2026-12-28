package Interfaces;


// records are immutable :)
record User(String name , int age)
{
    boolean adult()
    {
        return age >= 18;
    }
}

public class Recordss {
    public static void main(String[] args) {

        User user = new User("Prathmesh" , 21);
//        user.name = "Prathmesh";
        System.out.println(user.name());
        System.out.println(user.age());
        User updatedUser = new User("Prathmesh badhe" , 22);

    }
}
