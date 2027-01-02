package CollectionAPIFramework;

import java.util.ArrayList;
import java.util.Iterator;

public class Iteratorr {
    public static void main() {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1); list.add(100); list.add(200);

        Iterator<Integer>values = list.iterator();
        while(values.hasNext())
        {
            System.out.println(values.next());
        }
    }
}
