import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class testing {

    @BeforeEach
    public void setUp() {
        Aspirant.value = 5;
    }

    @Test
    public void test_ex1_2(){
        /* test dels exercici 1 i 2 de la classe Cansons*/
        String[] list = {"LALALA", "OEOE", "TACHAN"};
        Cansons unes = new Cansons();
        for( int i = 0; i< list.length; i++) {
            int finalI = i;
            assertDoesNotThrow(()->unes.addCanco(list[finalI]));
        }
        for( int i = 0; i< list.length; i++) {
            int finalI = i;
            assertThrows(Exception.class,()->unes.addCanco(list[finalI]));
        }
        String esperat = "";
        for( int i = list.length-1; i>= 0;  i--) {
            esperat += list[i];
        }
        assertEquals(esperat, unes.totesCancons());
    }

    @Test
    void afegirAspirants() {
        Academia una = new Academia();
        assertEquals("", una.getAspirants());
        Persona[] persones = new Persona[]{
                new Persona("Anna", 12345678L),
                new Persona("Joan", 87654321L),
                new Persona("Maria", 11223344L)
        };
        int[] numeros = new int[]{3, 2, 1};
        una.afegirAspirants(persones,numeros);
        assertEquals("Maria;Joan;Anna;", una.getAspirants());
    }

    @Test
    void crearConcursants() {
        Academia una = new Academia();
        assertEquals("", una.getAspirants());
        Persona[] persones = new Persona[]{
                new Persona("Anna", 12345678L),
                new Persona("Joan", 87654321L),
                new Persona("Maria", 11223344L)
        };
        int[] numeros = new int[]{1, 2, 3};
        una.afegirAspirants(persones,numeros);
        assertEquals("Anna;Joan;Maria;", una.getAspirants());
        //inici del test crear concursants:
        assertEquals("", una.getConcursants());
        una.crearConcursants(4);
        assertEquals("Maria;Joan;Anna;",una.getConcursants());
        una.crearConcursants(5);
        assertEquals("Maria;Joan;",una.getConcursants());
        una.crearConcursants(7);
        assertEquals("Maria;",una.getConcursants());
        una.crearConcursants(20);
        assertEquals("",una.getConcursants());
    }

    @Test
    void eliminarConcursant() {
        Academia una = new Academia();
        assertEquals("", una.getAspirants());
        Persona[] persones = new Persona[]{
                new Persona("Anna", 12345678L),
                new Persona("Joan", 87654321L),
                new Persona("Maria", 11223344L)
        };
        int[] numeros = new int[]{1, 2, 3};
        una.afegirAspirants(persones,numeros);
        assertEquals("Anna;Joan;Maria;", una.getAspirants());
        assertEquals("", una.getConcursants());
        una.crearConcursants(4);
        assertEquals("Maria;Joan;Anna;",una.getConcursants());
        //inici del test eliminar concursants:
        una.EliminarConcursant(1);
        assertEquals("Maria;Joan;Anna;",una.getConcursants());
        una.EliminarConcursant(87654321L);
        assertEquals("Maria;Anna;",una.getConcursants());
        una.EliminarConcursant(11223344L);
        assertEquals("Anna;",una.getConcursants());
        una.EliminarConcursant(12345678L);
        assertEquals("",una.getConcursants());
    }

    @Test
    void trobaPuntuacioAspirant() throws Exception {
        Academia una = new Academia();
        assertEquals("", una.getAspirants());
        Persona[] persones = new Persona[]{
                new Persona("Anna", 12345678L),
                new Persona("Joan", 87654321L),
                new Persona("Maria", 11223344L)
        };
        int[] numeros = new int[]{3, 2, 1};
        una.afegirAspirants(persones,numeros);
        assertEquals("Maria;Joan;Anna;", una.getAspirants());
        assertEquals(9,una.trobaPuntuacioAspirant(1));
        assertEquals(7,una.trobaPuntuacioAspirant(2));
        assertEquals(5,una.trobaPuntuacioAspirant(3));
        assertThrows(Exception.class,()->{una.trobaPuntuacioAspirant(5);});
    }
}
