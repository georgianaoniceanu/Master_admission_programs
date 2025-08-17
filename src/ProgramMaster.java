import java.io.Serializable;

public class ProgramMaster implements Comparable<ProgramMaster>, Serializable {
    private final int codProgram;
    private final String codFacultate;
    private final String denumire;
    private final int nrLocuri;

    public ProgramMaster(int codProgram, String codFacultate, String denumire, int nrLocuri) {
        this.codProgram = codProgram;
        this.codFacultate = codFacultate;
        this.denumire = denumire;
        this.nrLocuri = nrLocuri;
    }

    public int getCodProgram() {
        return codProgram;
    }

    public String getCodFacultate() {
        return codFacultate;
    }

    public String getDenumire() {
        return denumire;
    }

    public int getNrLocuri() {
        return nrLocuri;
    }

    @Override
    public String toString() {
        return "ProgramMaster{" +
                "codProgram=" + codProgram +
                ", codFacultate='" + codFacultate + '\'' +
                ", denumire='" + denumire + '\'' +
                ", nrLocuri=" + nrLocuri +
                '}';
    }

    @Override
    public int compareTo(ProgramMaster o) {
        return Integer.compare(o.getNrLocuri(), this.getNrLocuri());
    }
}
