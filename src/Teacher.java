import java.util.ArrayList;
import java.util.List;

public class Teacher{

    private String id;
    private String name;
    private String email;
    private List<Curse> cursos;

    public Teacher(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.cursos = new ArrayList<>();
    }

    public void crearCurso(Curse curso) {
        cursos.add(curso);
    }

    public void calificar(String idUser) {
        System.out.println("Calificando usuario con ID: " + idUser);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}