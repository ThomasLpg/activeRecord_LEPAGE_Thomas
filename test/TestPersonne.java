import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class TestPersonne {
    @BeforeEach
    public void init(){
        Personne p1 = new Personne("Lepage", "Thomas");
        Personne p2 = new Personne("Deflou", "Maxime");
        Personne p3 = new Personne("Mathiot", "Theo");
    }

    @Test
    public void testfindALL() throws SQLException {
        ArrayList<Personne> liste = Personne.findAll();
        
        for (Personne p : liste){
            System.out.println(p.toString());
        }
    }

    @Test
    public void testFindById() throws SQLException {
        Personne p = Personne.findById(1);
        Personne pTest = new Personne("Spielberg", "Steven");
        pTest.setId(1);

        assertEquals(pTest, p);
    }

    @Test
    public void testFindByName() throws SQLException {
        ArrayList<Personne> list = Personne.findByName("Fincher");

        Personne p = list.get(0);
        Personne pTest = new Personne("Fincher", "David");
        pTest.setId(4);

        assertNotNull(p);
        assertEquals(pTest, p);
    }

}
