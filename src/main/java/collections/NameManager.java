
package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class NameManager {

    private List<String> names = new ArrayList<>();

    public void addName(String name) {
        if (name != null) {
            names.add(name);
        }
    }

    public void printNames() {
        for (String name : names) {
            System.out.println(name);
        }
    }

    public void removeLongNames() {
        Iterator<String> iterator = names.iterator();

        while (iterator.hasNext()) {
            String name = iterator.next();

            if (name.length() > 15) {
                iterator.remove();
            }
        }
    }

    public List<String> getNames() {
        return new ArrayList<>(names);
    }
}
