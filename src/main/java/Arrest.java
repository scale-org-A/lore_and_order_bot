public class Arrest {

    private String police;
    private String name;
    private String location;
    private String time;
    private final BotMessages bm;

    public Arrest(String name, String location, String time) {
        bm = new BotMessages();
        this.name = name;
        this.location = location;
        this.time = time;
    }

    public Arrest(String police) {
        bm = new BotMessages();
        this.police = police;
        this.name = "";
        this.location = "";
        this.time = "";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getPolice() {
        return police;
    }

    public void setPolice(String police) {
        this.police = police;
    }

    public String userToString() {
        return bm.getUserArrestMessage(name, location, time);
    }

    public String adminToString() {
        return bm.getAdminArrestMessage(police, name, location, time);
    }

    public boolean isComplete() {
        return name != null && !name.isEmpty() &&
                time != null && !time.isEmpty() &&
                location != null && !location.isEmpty();
    }

}
