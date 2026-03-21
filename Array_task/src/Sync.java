import java.util.ArrayList;
import java.util.Collections;

public class Sync {
    public static void main(String[] args) {
        ArrayList<String> phone = new ArrayList<>();
        phone.add("Dan");
        phone.add("Rus");

        ArrayList<String> sim = new ArrayList<>();
        sim.add("sane");
        sim.add("kagorta");

        ArrayList<String> allContacts = new ArrayList<>();

        allContacts.addAll(phone);

        for (String name : sim) {
            if (!allContacts.contains(name)) {
                allContacts.add(name);
            }
        }

        Collections.sort(allContacts);
        System.out.println("Общий список: " + allContacts);
    }
}