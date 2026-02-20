import java.util.ArrayList;
import java.util.List;

public class User {

    private String id;
    private String name;
    private String email;
    private final List<Inscription> inscriptions;

    public User(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.inscriptions = new ArrayList<>();
    }

    public void inscribirse(Curse curse) {
        Inscription inscription = new Inscription(curse);
        inscriptions.add(inscription);
    }

    public void cancelar(Curse curse) {
        for (Inscription i : inscriptions) {
            if (i.getCurse().equals(curse)) {
                i.setEstado(EstadoInscription.CANCELADO);
            }
        }
    }

    public void listarCursos(EstadoInscription estado) {
        for (Inscription i : inscriptions) {
            if (i.getEstado() == estado) {
                System.out.println(i.getCurse().getTitle());
            }
        }
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<Inscription> getInscriptions() {
        return inscriptions;
    }
}