package CollectionAPIFramework;

import java.util.HashMap;
import java.util.Map;

public class Mapp {
    public static void main() {
        Map<Integer , String> students = new HashMap<>();
        students.put(1,"Prathmesh");
        students.put(2, "Tanmay");
        students.put(3, "Sarthak");
        students.put(4, "Dhiraj");
        students.put(5, "Rashi");
        students.put(6, "Aastha");
        System.out.println(students.keySet());
        System.out.println(students.values());
        System.out.println(students);

        for(Integer key :students.keySet())
        {
            System.out.println(key + " : " + students.get(key));
        }

    }
}
