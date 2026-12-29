import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class Menu {
    private List<KeyboardRow> menu;

    public List<KeyboardRow> getMenu() {
        return menu;
    }

    public Menu() {
        KeyboardRow row1 = new KeyboardRow();
        row1.add("Crêpe: Nutella");

        KeyboardRow row2 = new KeyboardRow();
        row2.add("Crêpe: Jam");

        KeyboardRow row3 = new KeyboardRow();
        row3.add("Crêpe: Cheese");

        KeyboardRow row4 = new KeyboardRow();
        row4.add("Crêpe: Biscoff");

        KeyboardRow row5 = new KeyboardRow();
        row5.add("Crêpe: Sugar");

        KeyboardRow row6 = new KeyboardRow();
        row6.add("Crêpe: Sugar & Lemon");

        KeyboardRow row7 = new KeyboardRow();
        row7.add("Vegan Crêpe: Jam");

        KeyboardRow row8 = new KeyboardRow();
        row8.add("Vegan Crêpe: Sugar");

        KeyboardRow row9 = new KeyboardRow();
        row9.add("Vegan Crêpe: Sugar & Lemon");

        KeyboardRow row10 = new KeyboardRow();
        row10.add("Tea");

        KeyboardRow row11 = new KeyboardRow();
        row11.add("Coffee Regular");

        menu = new ArrayList<>(List.of(row1, row2, row3, row4, row5, row6, row7, row8, row9, row10, row11));
    }

    public String remove(String itemName) {
        Iterator<KeyboardRow> iterator = menu.iterator();
        while (iterator.hasNext()) {
            KeyboardRow row = iterator.next();
            if (row.contains(itemName)) {
                iterator.remove();
                return "Item \"" + itemName + "\" removed successfully.";
            }
        }
        return "Item \"" + itemName + "\" not found.";
    }

    public void add(String item) {
        KeyboardRow newRow = new KeyboardRow();
        newRow.add(item);
        menu.add(newRow);
    }
}
