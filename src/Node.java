class Node {
    NodeA inf;
    //referencia al node de l’Acb que té les dades de l’aspirant que s’ha convertit en concursant
    Cansons titols;
    //referencia a un objecte Cansons amb totes les cançons que interpreta el concursant
    Node seg;
    public Node(NodeA inf1, Cansons inf2, Node seg) {
        this.inf = inf1;
        this.titols = inf2;
        this.seg = seg;
    }
    @Override
    public String toString() {
        String aux = this.inf.toString();
        if( this.seg != null) aux += this.seg.toString();
        return aux;
    }
} //fi classe