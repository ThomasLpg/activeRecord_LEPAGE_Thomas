import activeRecord.Film;
import activeRecord.Personne;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;

import static org.testng.AssertJUnit.assertEquals;
import static org.testng.AssertJUnit.assertNull;

public class TestFilm {
    private Film f1;
    private Film f2;
    private Film f3;
    private Film f4;
    private Film f5;
    private Film f6;
    private Film f7;




    @BeforeEach
    public void init() throws SQLException {
        Personne.createTable();

        Personne p1 = new Personne("Spielberg", "Steven");
        Personne p2 = new Personne("Scott", "Ridley");
        Personne p3 = new Personne("Kurbrick", "Stanley");
        Personne p4 = new Personne("Fincher", "David");

        p1.save();
        p2.save();
        p3.save();
        p4.save();

        Film.createTable();

        Personne spielberg = Personne.findById(1);
        Personne scott = Personne.findById(2);
        Personne kubrick = Personne.findById(3);
        Personne fincher = Personne.findById(4);

        f1 = new Film("Arche perdue", spielberg);
        f2 = new Film("Alien", scott);
        f3 = new Film("Temple Maudit", spielberg);
        f4 = new Film("Blade Runner", scott);
        f5 = new Film("Alien3", fincher);
        f6 = new Film("Fight Club", fincher);
        f7 = new Film("Orange Mecanique", kubrick);

        f1.save();
        f2.save();
        f3.save();
        f4.save();
        f5.save();
        f6.save();
        f7.save();
    }

    @AfterEach
    public void end() throws SQLException{
        Film.deleteTable();
        Personne.deleteTable();
    }



    @Test
    public void testFindById() throws SQLException{
        Film film = Film.findById(1);

        assertEquals(film, f1);
    }

    @Test
    public void testSaveExiste() throws SQLException{
        f1.setTitre("Titanic");
        f1.save();

        assertEquals("Titanic", Film.findById(1).getTitre());
    }

    @Test
    public void testSaveExistePas() throws SQLException{
        Personne p = new Personne("Lepage", "Thomas");
        p.save();
        Film f8 = new Film("TitreExistePas", p);
        f8.save();

        assertEquals(f8, Film.findById(f8.getId()));
    }

    @Test
    public void testDelete() throws SQLException{
        int id = f7.getId();
        f7.delete();

        assertNull(Film.findById(id));
        assertEquals(-1, f7.getId());
    }

    @Test
    public void TestFindByRealisateur() throws SQLException{
        Personne spielberg = Personne.findById(1);
        Film.findByRealisateur(spielberg);
    }



}
