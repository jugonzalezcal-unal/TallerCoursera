public class Lection {

    private String id;
    private String title;
    private int duration;

    public Lection(String id, String title, int duration) {
        this.id = id;
        this.title = title;
        this.duration = duration;
    }

    public String getId() {
        return id;
    }
}