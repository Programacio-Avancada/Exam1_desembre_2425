public class AcbEnll implements Acb {
    private NodeA arrel;
    public AcbEnll() {
        arrel = null;
    }

    public Node crearSequencia_ex4(int puntuacio) {
        if (arrel==null) return null;
        return arrel.crearSequencia_REC_ex4(puntuacio, null);
    }

    public Comparable hiEs_ex6(Comparable e) {
        if (arrel==null) return null;
        return arrel.hiEs_REC_ex6(e); // nou mètode recursiu a la classe NodeA
    }

    // suposem implementats els mètodes de la interfície

    @Override
    public void Inserir(Comparable element) throws Exception {
        if(element == null)
            throw new IllegalArgumentException("El paràmetre és nul");

        if(this.arrel == null)
            this.arrel = new NodeA(element);
        else
            this.arrel.inserirRecursive(element);
    }

    @Override
    public void Esborrar(Comparable e) throws Exception {

    }

    @Override
    public boolean Membre(Comparable e) {
        return false;
    }

    @Override
    public Comparable Arrel() throws Exception {
        return null;
    }

    @Override
    public Acb FillEsquerre() throws Exception {
        return null;
    }

    @Override
    public Acb FillDret() throws Exception {
        return null;
    }

    @Override
    public boolean ArbreBuit() {
        return false;
    }

    @Override
    public void Buidar() {

    }

    // mètode implementat pels testos

    @Override
    public String toString() {
        if( this.arrel == null) return "";
        return this.arrel.toString();
    }
}