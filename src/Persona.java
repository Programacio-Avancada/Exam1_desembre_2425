public class Persona {
    private String nom;
    private long dni; // sense lletra
    public Persona(String nom, long dni) {
        this.nom = nom;
        this.dni = dni;
    }
    public long getDni() { return dni;}
    public String getNom() { return nom;}
}