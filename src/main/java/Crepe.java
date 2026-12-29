import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.util.List;

public class Crepe {

    private String name;
    private String item;
    private int quantity;
    private String location;
    private String specialRequests;
    private final BotMessages bm;


    public Crepe(String name, String item, int quantity, String location, String specialRequests) {
        bm = new BotMessages();
        this.name = name;
        this.item = item;
        this.quantity = quantity;
        this.location = location;
        this.specialRequests = specialRequests;
    }

    // default crepe object
    public Crepe(String name) {
        bm = new BotMessages();
        this.name = name;
        this.item = "NA";
        this.quantity = 0;
        this.location = "NA";
        this.specialRequests = "NA";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getSpecialRequests() {
        return specialRequests;
    }

    public void setSpecialRequests(String specialRequests) {
        this.specialRequests = specialRequests;
    }

    public String adminToString() {
        return bm.getAdminOrderMessage(this.name, this.item, this.quantity, this.location, this.specialRequests);
    }

    public String userToString() {
        return bm.getUserOrderMessage(this.item, this.quantity, this.location, this.specialRequests);
    }

    public boolean isComplete() {
        return name != null && !name.isEmpty() &&
                item != null && !item.isEmpty() &&
                quantity > 0 && quantity <= 10 &&
                location != null && !location.isEmpty();
    }
}
