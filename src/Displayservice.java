
import java.util.ArrayList;

public class Displayservice {
    public void displayAll(ArrayList<Printable> items) {
        for (Printable item : items) {
            System.out.println(item.getDisplayText());
        }
    }
}
