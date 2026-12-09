package activeRecord;

import java.sql.*;
import java.util.ArrayList;

public class Film {
    private String titre;
    private int id;
    private int id_real;

    public Film(String t, Personne p){
        this.titre = t;
        this.id_real = p.getId();
        this.id=-1;
    }

    private Film(int id, int id_real, String titre){
        this.id = id;
        this.id_real=id_real;
        this.titre = titre;
    }

    public String getTitre() {
        return titre;
    }

    public int getId() {
        return id;
    }

    public int getId_real() {
        return id_real;
    }

    public static Film findById(int numFilm) throws SQLException {
        Connection connec = DBConnection.getInstance();

        String SQLPrep = "SELECT * FROM Film " +
                "WHERE id = ?";

        PreparedStatement preparedStatement = connec.prepareStatement(SQLPrep);
        preparedStatement.setInt(1, numFilm);

        ResultSet rs = preparedStatement.executeQuery();

        while (rs.next()){
            String titre = rs.getString("titre");
            int id = rs.getInt("id");
            int id_real = rs.getInt("id_rea");

            return new Film(id, id_real, titre);
        }
        return null;

    }

    public Personne getRealisateur() throws SQLException {
        return Personne.findById(this.id_real);

    }

    public static void createTable() throws SQLException {
        Connection connect = DBConnection.getInstance();

        String SQLPrep = "CREATE TABLE Film (" +
                "id int(11) NOT NULL AUTO_INCREMENT, " +
                "titre varchar(40) NOT NULL, " +
                "id_rea int(11) DEFAULT NULL, " +
                "PRIMARY KEY (id), " +
                "FOREIGN KEY (id_rea) REFERENCES Personne(id) " +
                ")";
        PreparedStatement preparedStatement = connect.prepareStatement(SQLPrep);
        preparedStatement.execute();
    }

    public static void deleteTable() throws SQLException{
        Connection connect = DBConnection.getInstance();

        String SQLPrep = "DROP TABLE Film";

        PreparedStatement preparedStatement = connect.prepareStatement(SQLPrep);

        preparedStatement.execute();
    }

    private void saveNew() throws SQLException {
        Connection connect = DBConnection.getInstance();

        if(this.id_real == -1){
            throw new RealisateurAbsentException("Il n'y a pas de réalisateur pour ce film");
        } else{
            String SQLPrep = "INSERT INTO Film(titre, id_rea) VALUES(?, ?)";

            PreparedStatement preparedStatement = connect.prepareStatement(SQLPrep, Statement.RETURN_GENERATED_KEYS);
            preparedStatement.setString(1, this.titre);
            preparedStatement.setInt(2, this.id_real);

            preparedStatement.execute();

            ResultSet keys = preparedStatement.getGeneratedKeys();
            if (keys.next()) {
                this.id = keys.getInt(1);
            }
        }

    }

    private void update() throws SQLException{
        Connection connect = DBConnection.getInstance();

        if(this.id_real == -1) {
            throw new RealisateurAbsentException("Il n'y a pas de réalisateur pour ce film");
        }
        else {
            String SQLPrep = "UPDATE Film SET id_rea = ?, titre = ? " +
                    "WHERE id = ?";

            PreparedStatement preparedStatement = connect.prepareStatement(SQLPrep);
            preparedStatement.setInt(1, this.id_real);
            preparedStatement.setString(2, this.titre);
            preparedStatement.setInt(3, this.id);

            preparedStatement.execute();
        }
    }

    public void save() throws SQLException {
        if(this.id == -1){
            this.saveNew();
        } else if (this.id != -1) {
            this.update();
        }
    }

    public void delete() throws SQLException{
        Connection connect = DBConnection.getInstance();

        String SQLPrep = "DELETE FROM Film WHERE id = ?";

        PreparedStatement preparedStatement = connect.prepareStatement(SQLPrep);
        preparedStatement.setInt(1, this.id);

        preparedStatement.executeUpdate();

        this.id = -1;
    }

    public static ArrayList<Film> findByRealisateur(Personne p) throws SQLException{
        Connection connect = DBConnection.getInstance();

        String SQLPrep = "SELECT * FROM Film WHERE id_rea = ?";

        int idp = p.getId();

        PreparedStatement preparedStatement = connect.prepareStatement(SQLPrep);
        preparedStatement.setInt(1, idp);
        preparedStatement.execute();

        ArrayList<Film> listeFilm = new ArrayList<>();

        ResultSet rs = preparedStatement.getResultSet();
        while(rs.next()){
            String titre = rs.getString("titre");
            int id = rs.getInt("id");
            int idReal = rs.getInt("id_rea");

            listeFilm.add(new Film(id, idReal, titre));
        }

        return listeFilm;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    @Override
    public boolean equals(Object obj) {
        return ((Film) obj).getId() == this.id && ((Film) obj).getId_real() == this.id_real && ((Film) obj).getTitre().equals(this.titre);
    }
}
