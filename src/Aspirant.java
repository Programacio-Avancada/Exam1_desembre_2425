public class Aspirant extends Persona implements Comparable<Aspirant> {
    private int numAspirant; // identificació del candidat
    private int puntuacio;

    public static int value = 5;
    public Aspirant(String nom, long dni, int numAspirant) {
        super(nom, dni);
        this.numAspirant = numAspirant;
        this.puntuacio = value; value += 2; //modificat per fer testos
    }
    public int getPuntuacio() { return this.puntuacio;}
    public void addPuntuacio(int punts) {
        this.puntuacio+=punts;
    }
    public int compareTo(Aspirant other) {
        return this.numAspirant - other.numAspirant;
    }

    @Override
    public String toString() {
        return super.getNom(); //+"_"+super.getDni()+"_"+this.numAspirant+"_"+this.puntuacio;
    }
}