import activeRecord.Personne;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.testng.AssertJUnit.assertNull;

public class TestPersonne {
    Personne p1;
    Personne p2;
    Personne p3;
    Personne p4;

    @BeforeEach
    //Creation table personne / insertion des données de test
    public void init() throws SQLException {
        Personne.createTable();

        p1 = new Personne("Spielberg", "Steven");
        p2 = new Personne("Scott", "Ridley");
        p3 = new Personne("Kurbrick", "Stanley");
        p4 = new Personne("Fincher", "David");

        p1.save();
        p2.save();
        p3.save();
        p4.save();

    }

    @AfterEach
    public void end() throws SQLException {
        Personne.deleteTable();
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


    @Test
    public void testSaveExiste() throws SQLException{
        Personne p5 = new Personne("Lepage", "Thomas");
        p5.save();

        System.out.println(p5);
        assertEquals(p5, Personne.findAll().getLast());

        p5.setNom("Lambda");
        p5.setPrenom("Lambda");

        p5.save();

        System.out.println(p5);
        assertEquals(p5, Personne.findAll().getLast());
    }


    @Test
    public void testSaveExistePas() throws SQLException{
        Personne p5 = new Personne("Lepage", "Thomas");
        p5.save();


        System.out.println(p5);

        assertEquals(p5, Personne.findAll().getLast());
    }


    @Test
    public void testDelete() throws SQLException{
        Personne p5 = new Personne("Lepage", "Thomas");

        p5.save();

        System.out.println(p5);

        int idp5 = p5.getId();
        p5.delete();

        assertNull(Personne.findById(idp5));
        System.out.println(p5);

    }
}
