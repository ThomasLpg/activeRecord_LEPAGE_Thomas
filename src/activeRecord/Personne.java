package activeRecord;

import java.sql.*;
import java.util.ArrayList;

public class Personne {
    private int id;
    private String nom;
    private String prenom;

    public Personne(String nom, String prenom){
        this.nom = nom;
        this.prenom = prenom;
        this.id = -1;
    }

    public void setId(int id){
        this.id=id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public static ArrayList<Personne> findAll() throws SQLException {
        ArrayList<Personne> listePersonne = new ArrayList<>();

        Connection connect = DBConnection.getInstance();

        String SQLPrep = "SELECT * FROM Personne;";
        PreparedStatement prep = connect.prepareStatement(SQLPrep);

        prep.execute();

        ResultSet rs = prep.getResultSet();
        // s'il y a un resultat
        while (rs.next()) {
            String nom = rs.getString("nom");
            String prenom = rs.getString("prenom");
            int id = rs.getInt("id");
            Personne p = new Personne(nom, prenom);
            p.setId(id);
            listePersonne.add(p);
        }

        return listePersonne;
    }

    public static Personne findById(int id) throws SQLException {
        Personne p = null;

        Connection connect = DBConnection.getInstance();

        String SQLPrep = "SELECT * FROM Personne" +
                " WHERE id = ?";
        PreparedStatement prep = connect.prepareStatement(SQLPrep);
        prep.setInt(1, id);

        prep.execute();

        ResultSet rs = prep.getResultSet();
        // s'il y a un resultat
        while (rs.next()) {
            String nom = rs.getString("nom");
            String prenom = rs.getString("prenom");
            int idP = rs.getInt("id");
            p = new Personne(nom, prenom);
            p.setId(idP);
        }

        return p;

    }

    public static ArrayList<Personne> findByName(String nomP) throws SQLException {
        ArrayList<Personne> liste = new ArrayList<>();

        Connection connect = DBConnection.getInstance();

        String SQLPrep = "SELECT * FROM Personne" +
                " WHERE nom = ?";

        PreparedStatement preparedStatement = connect.prepareStatement(SQLPrep);
        preparedStatement.setString(1, nomP);

        preparedStatement.execute();

        ResultSet rs = preparedStatement.getResultSet();
        while(rs.next()){
            String nom = rs.getString("nom");
            String prenom = rs.getString("prenom");
            int id = rs.getInt("id");
            Personne p = new Personne(nom, prenom);
            p.setId(id);
            liste.add(p);
        }
        return liste;
    }

    public static void createTable() throws SQLException {
        Connection connect = DBConnection.getInstance();

        String SQLPrep = "CREATE TABLE Personne (" +
                "id INT(11) NOT NULL AUTO_INCREMENT, " +
                "nom VARCHAR(40) NOT NULL, " +
                "prenom VARCHAR(40) NOT NULL, " +
                "PRIMARY KEY (id));";

        PreparedStatement preparedStatement = connect.prepareStatement(SQLPrep);

        preparedStatement.execute();
    }

    public static void deleteTable() throws SQLException {
        Connection connect = DBConnection.getInstance();

        String SQLPrep = "DROP TABLE Personne";

        PreparedStatement preparedStatement = connect.prepareStatement(SQLPrep);

        preparedStatement.execute();
    }

    private void saveNew() throws SQLException{
        Connection connect = DBConnection.getInstance();
        String SQLPrep = "INSERT INTO Personne (nom, prenom) VALUES (?, ?)";

        PreparedStatement preparedStatement = connect.prepareStatement(SQLPrep, Statement.RETURN_GENERATED_KEYS);
        preparedStatement.setString(1, this.nom);
        preparedStatement.setString(2, this.prenom);
        preparedStatement.executeUpdate();

        ResultSet keys = preparedStatement.getGeneratedKeys();
        if (keys.next()) {
            this.id = keys.getInt(1);
        }
    }

    private void update() throws SQLException{
        Connection connect = DBConnection.getInstance();

        String SQLPrep = "UPDATE Personne SET nom = ?, prenom = ? " +
                "WHERE id = ? ";
        PreparedStatement preparedStatement = connect.prepareStatement(SQLPrep, Statement.RETURN_GENERATED_KEYS);
        preparedStatement.setString(1, this.nom);
        preparedStatement.setString(2, this.prenom);
        preparedStatement.setInt(3, this.id);
        preparedStatement.executeUpdate();

        ResultSet keys = preparedStatement.getGeneratedKeys();
        if (keys.next()) {
            this.id = keys.getInt(1);
        }
    }

    public void save() throws SQLException{
        if(this.id == -1){
            saveNew();
        } else if (id !=-1) {
            update();
        }
    }

    public void delete() throws SQLException{
        Connection connect = DBConnection.getInstance();

        String SQLprep = "DELETE FROM Personne " +
                "WHERE id = ? ";

        PreparedStatement preparedStatement = connect.prepareStatement(SQLprep);

        preparedStatement.setInt(1, this.id);

        preparedStatement.executeUpdate();

        this.setId(-1);
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    @Override
    public boolean equals(Object obj) {
        return ((Personne) obj).getId() == this.id && ((Personne) obj).getNom().equals(this.nom) && ((Personne) obj).getPrenom().equals(this.prenom);
    }

    public String toString(){
        return id + " " + nom + " " + prenom;
    }
}
