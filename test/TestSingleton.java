import activeRecord.DBConnection;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.sql.Connection;
import java.sql.SQLException;

public class TestSingleton {

    @Test
    public void testSingleton() throws SQLException {
        Connection c1 = DBConnection.getInstance();
        Connection c2 = DBConnection.getInstance();

        Assert.assertSame(c1, c2);
    }

    @Test
    public void testSetNomDB() throws SQLException {
        Connection c1 = DBConnection.getInstance();

        DBConnection.setNomDB("base2");
        Connection c2 = DBConnection.getInstance();

        Assert.assertNotSame(c1, c2);
    }

}
