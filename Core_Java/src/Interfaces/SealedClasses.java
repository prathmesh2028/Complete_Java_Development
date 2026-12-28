package Interfaces;


// specifies the classes that are alowed to extend the sealed classes

sealed class Animal permits Dog
{

}
final class Dog extends Animal
{
    void print()
    {
        System.out.println("THis is dof class in animal");
    }
}
//class Horse extends Animal
//{
//
//}
public class SealedClasses {
    public static void main(String[] args) {

    }
}
