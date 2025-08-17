import java.util.List;

public class Candidat implements Comparable<Candidat>{
    private final String nume;
    private final List<Optiune> optiuni;

    public Candidat(String nume, List<Optiune> optiuni) {
        this.nume = nume;
        this.optiuni = optiuni;
    }

    public String getNume() {
        return nume;
    }

    public List<Optiune> getOptiuni() {
        return optiuni;
    }

    @Override
    public String toString() {
        return "Candidat{" +
                "nume='" + nume + '\'' +
                ", optiuni=" + optiuni +
                '}';
    }

    @Override
    public int compareTo(Candidat o) {
        return this.getNume().compareTo(o.getNume());
    }
}
