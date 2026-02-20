import java.util.ArrayList;
import java.util.List;

public class Curse {

    private final String title;
    private String description;
    private String category;
    private NivelCurso level;
    private final List<Lection> electioneers;
    private Teacher teacher;

    public Curse(String title, String description, String category,
                 NivelCurso level, Teacher teacher) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.level = level;
        this.teacher = teacher;
        this.electioneers = new ArrayList<>();
    }

    public void addLection(Lection lection) {
        electioneers.add(lection);
    }

    public String getTitle() {
        return title;
    }

    public List<Lection> getLections() {
        return electioneers;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public NivelCurso getLevel() {
        return level;
    }

    public void setLevel(NivelCurso level) {
        this.level = level;
    }
}