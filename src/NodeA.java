/* La classe NodeA no serà privada dins de la classe AcbEnll,
 * té una visibilitat de paquet per possibilitar el seu ús en qualsevol de
 * les classe d’aquest disseny.
 * Recorda que una col·lecció Acb només pot emmagatzemar objectes que tenen
 * establerta una relació d’ordre -interfície Comparable-.
 */
class NodeA {
    Comparable inf;
    NodeA esq, dret;
    public NodeA(Comparable e) {
        this.inf = e;
        this.esq = null;
        this.dret = null;
    }

    public Node crearSequencia_REC_ex4(int puntuacio, Node aux) {
        if (puntuacio < ((Aspirant) inf).getPuntuacio()) {
            aux = new Node(new NodeA(this.inf), new Cansons(), aux);
        }
        if (esq != null)
            aux= esq.crearSequencia_REC_ex4(puntuacio, aux);
        if (dret != null)
            aux=dret.crearSequencia_REC_ex4(puntuacio, aux);
        return aux;
    }
    public Comparable hiEs_REC_ex6(Comparable e) {
        int a = inf.compareTo(e);
        if (a == 0)
            return inf;
        if (a > 0) {
            if (esq != null)
                return esq.hiEs_REC_ex6(e);
            return null; // Cal retornar NUll si no hi és!!!!!
        } else {
            if (dret != null)
                return dret.hiEs_REC_ex6(e);
            return null; // Cal retornar NUll si no hi és!!!!!
        }
    }
    // mètodes afegits per fer testing

    @Override
    public String toString() {
        String aux = "";
        if( this.esq != null) aux += this.esq.toString();
        aux += this.inf.toString() + ";";
        if( this.dret != null) aux += this.dret.toString();
        return aux;
    }
    public void inserirRecursive(Comparable element) throws Exception {
        int num = element.compareTo(this.inf);

        if(num == 0)
            throw new RuntimeException("L'element ja existeix");

        else if(num < 0)
            if(this.esq == null)
                this.esq = new NodeA(element);
            else
                this.esq.inserirRecursive(element);
        else
        if(this.dret == null)
            this.dret = new NodeA(element);
        else
            this.dret.inserirRecursive(element);
    }
}
