/* La classe Academia emmagatzema
 * tots els aspirants del concurs -en un Acb-
 * i també els aspirants que són concursants -en una seqüència enllaçada de nodes-.
 */
public class Academia {
    //Atributs
    private Acb aspirants; //conté objectes Aspirant
    private Node concursants;//Seqüència enllaçada sense capçalera no ordenada
    public Academia() {
        aspirants = new AcbEnll();
        concursants = null; //sense capçalera
    }
    public void afegirAspirants(Persona[] a, int numeros[]) {
        /*        Exercici 3 – 1 punt
         Implementa el mètode per afegir dins del magatzem d’aspirants
        totes les persones donades al paràmetre. El número d’aspirant de
        cada persona està a la mateixa posició d’índex al vector del segon
        paràmetre. L’arbre ha de contenir objectes Aspirant. Els vectors
        estan completament plens*/
        for (int i = 0; i < a.length; i++) {
            try {
                aspirants.Inserir(new Aspirant(a[i].getNom(), a[i].getDni(), numeros[i]));
                System.out.println("Aspirant " + a[i].getNom() + " afegit");
            } catch (Exception _e) {
                System.out.println("Error a l'afegir l'aspirant " + a[i].getNom());
            }
        }
    }
    public void crearConcursants(int puntuacio) {
        /*        Exercici 4 – 3 punts
         El mètode crea el magatzem de concursants. Aquests seran
        aquells aspirants que tenen una puntuació superior a la indicada
        per paràmetre. Adonat de què els aspirants estan en una arbre, i
        només aquells que seran concursants s’han d’ubicar dins de la
        seqüència enllaçada. Ajudat de mètodes privats que pots incloure
        i implementar en qualsevol de les classes que ho permetin. No pots
        usar magatzems entremitjos, directament de l’arbre s’ha d’inserir
        a la seqüència enllaçada*/

        concursants = ((AcbEnll) aspirants).crearSequencia_ex4(puntuacio);

    }
    public void EliminarConcursant(long dni){
        /*        Exercici 5 – 2 punts
         El mètode ha d’eliminar un concursant -treure’l de la seqüència
        enllaçada-. Ha resultat expulsat a la gala. El paràmetre
        especifica el dni del concursant eliminat, si resulta que no és
        concursant el mètode no fa res*/
        Aspirant persona;
        if (concursants != null) {
            persona = (Aspirant) (concursants.inf.inf);
            if (persona.getDni() == dni)
                concursants = concursants.seg; // era el primer
            else { // cerca - cal anar atrassats
                Node aux = concursants;
                while (aux.seg != null) {
                    persona = (Aspirant) (aux.seg.inf.inf);
                    if (persona.getDni() == dni){
                        aux.seg = aux.seg.seg;
                        break;
                    } else
                        aux = aux.seg;
                }
            }
        } //ELSE NO FEM RES, no hi es
    }
    public int trobaPuntuacioAspirant(int numeroAspirant) throws Exception{
        /*        Exercici 6 – 1.5 punts
         El mètode ha de localitzar la puntuació obtinguda en el càsting
        d’un aspirant a partir del seu número d’aspirant. Llança excepció
        si no hi és.
        Has d’aplicar una cerca en el magatzem d’aspirants, cal que sigui
        eficient. Pots afegir mètodes en qualsevol classe que ho permeti*/
        Aspirant a = new Aspirant(" ", 0L, numeroAspirant);
        //Només interessa numero aspirant
        a = (Aspirant) ((AcbEnll)aspirants).hiEs_ex6(a);
        if (a==null) throw new Exception("NO hi és");
        return a.getPuntuacio();
    }

    // mètode implementat pels testos

    public String getAspirants() {
        if( this.aspirants == null) return "";
        return this.aspirants.toString();
    }
    public String getConcursants() {
        if( this.concursants == null) return "";
        return this.concursants.toString();
    }
}

