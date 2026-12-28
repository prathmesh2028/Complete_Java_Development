package Interfaces;

enum Status {
    PENDING,
    SUCCESS,
    FAILED;
    void printAll()
    {
        for(Status s : Status.values())
        {
            System.out.print(s + " ");
        }
    };
    void print()
    {
        System.out.println(this);
    }
}

enum Level {
    LOW(0),
    MEDIUM(1),
    HIGH(2);
    private final int value;
    Level (int value)
    {
        this.value = value;
    }
    public int getValue()
    {
        return value;
    }
}

public class Enums {
    public static void main(String[] args) {
        Status success = Status.SUCCESS;
        success.print();
        success.printAll();
        Status.FAILED.print();


        System.out.println();

        Level level = Level.HIGH;
        System.out.println(level.getValue());
    }
}
