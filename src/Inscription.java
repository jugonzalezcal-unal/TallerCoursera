import java.util.ArrayList;
import java.util.List;

public class Inscription {

    private String dateInscription;
    private EstadoInscription estado;
    private Curse curse;
    private List<String> leccionesCompletadas;

    public Inscription(Curse curse) {
        this.curse = curse;
        this.estado = EstadoInscription.ACTIVO;
        this.leccionesCompletadas = new ArrayList<>();
    }

    public float calcularProgreso() {
        int total = curse.getLections().size();
        if (total == 0) return 0;
        return ((float) leccionesCompletadas.size() / total) * 100;
    }

    public boolean verificarFinalizacion() {
        if (leccionesCompletadas.size() == curse.getLections().size()) {
            this.estado = EstadoInscription.FINALIZADO;
            return true;
        }
        return false;
    }

    public void leccionCompletada(String idLeccion) {
        if (!leccionesCompletadas.contains(idLeccion)) {
            leccionesCompletadas.add(idLeccion);
        }
    }

    public Curse getCurse() {
        return curse;
    }

    public EstadoInscription getEstado() {
        return estado;
    }

    public void setEstado(EstadoInscription estado) {
        this.estado = estado;
    }

    public String getDateInscription() {
        return dateInscription;
    }

    public void setDateInscription(String dateInscription) {
        this.dateInscription = dateInscription;
    }
}