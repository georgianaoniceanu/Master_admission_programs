public class Optiune {
    private final int codProgram;
    private final double punctaj;

    public Optiune(int codProgram, double punctaj) {
        this.codProgram = codProgram;
        this.punctaj = punctaj;
    }

    public int getCodProgram() {
        return codProgram;
    }

    public double getPunctaj() {
        return punctaj;
    }

    @Override
    public String toString() {
        return "Optiune{" +
                "codProgram=" + codProgram +
                ", punctaj=" + punctaj +
                '}';
    }
}
