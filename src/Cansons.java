public class Cansons{
    private class nodeC {
        private String nom; //Nom canço+autor;
        private nodeC seg;
        public nodeC(String inf){this(inf, null);}
        public nodeC(String inf, nodeC seg) {
            this.nom = inf;
            this.seg = seg;
        }
        public String exercici2(){
            String aux = this.nom;
            if( this.seg != null)
                return this.seg.exercici2() + aux; // sentit invers
            return aux;
        }
    }
    private nodeC cancons;
    /*Aquest atribut referencia al primer element de la seqüència enllaçada,
    un node per a cadascuna de les cançons. La seqüència sense capçalera
    està ordenada ascendentment pel nom. Evidentment no poden haver
    repetits*/
    public Cansons() { cancons = null; /*seqüència buida*/ }
    public void addCanco(String canco) throws Exception{
        /*        Exercici 1- 1.5 punts
         Implementa el mètode per afegir un nou node a la seqüència
        enllaçada. Si la cançó a afegir ja està al magatzem es llança una
        excepció. Recorda que la seqüència no té capçalera i està
        ordenada. S’ha d’afegir al lloc adient per mantenir l’ordenació.
        Es valorarà l’eficiència*/
        if (cancons==null)
            cancons = new nodeC(canco);
        else {
            if (cancons.nom.compareTo(canco) == 0)
                throw new Exception("Ja hi és");
            if (cancons.nom.compareTo(canco) > 0) //davant de tot, més petit que tots
                cancons = new nodeC(canco, cancons.seg);
            else {
                nodeC aux = cancons;
                while (aux.seg != null && aux.seg.nom.compareTo(canco) < 0) {
                    aux = aux.seg;
                }
                if (aux.seg != null && aux.seg.nom.compareTo(canco) == 0)
                    throw new Exception("Ja hi és");
                //hem trobat el lloc on afegir-ho
                aux.seg = new nodeC(canco, aux.seg);
            }
        }
    }
    public String totesCancons() {
        /*        Exercici 2 – 1 punt
         Implementa el mètode per crear i retornar un string amb totes
        les cançons de la seqüència. L’String a crear ha d’estar ordenat
        en sentit invers -descendent- a com ho està la seqüencia
        enllaçada. Per això es demana que la implementació sigui RECURSIVA
        i sense usar magatzems auxiliars per “traspassar les dades” -tal
        com es fa el recorregut de la seqüència s’ha de posar a l’String
        a retornar-. Si ho trobes necessari pots afegir mètodes privats,
        tant a la classe nodeC com a la Cansons. Prohibit usar mètodes de
        la classe String*/
        if (cancons==null) return null;
        return cancons.exercici2(); //mètode recursiu implementat a la classe NodeC
    }
}
