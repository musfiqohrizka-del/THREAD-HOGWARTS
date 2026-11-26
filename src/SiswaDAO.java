import java.sql.*;
import java.util.ArrayList;

public class SiswaDAO {

    String url = "jdbc:mysql://localhost:3306/db_thread";
    String user = "root";
    String password = "";

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    public ArrayList<Object[]> tampilkanData() throws SQLException {

        ArrayList<Object[]> daftarSiswa = new ArrayList<>();

        String sql = "SELECT * FROM siswa";

        try (
            Connection conn = getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {
                daftarSiswa.add(new Object[] {
                    rs.getInt("id"),
                    rs.getString("nama"),
                    rs.getString("asrama"),
                    rs.getInt("tahun")
                });
            }
        }

        return daftarSiswa;
    }

    public void tambahData(String nama, String asrama, int tahun)
            throws SQLException {

        String sql = "INSERT INTO siswa (nama, asrama, tahun) VALUES (?, ?, ?)";

        try (Connection conn = getConnection()) {

            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, nama);
                ps.setString(2, asrama);
                ps.setInt(3, tahun);

                ps.executeUpdate();

                conn.commit();

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public void ubahData(int id, String nama, String asrama, int tahun)
            throws SQLException {

        String sql = "UPDATE siswa SET nama=?, asrama=?, tahun=? WHERE id=?";

        try (Connection conn = getConnection()) {

            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, nama);
                ps.setString(2, asrama);
                ps.setInt(3, tahun);
                ps.setInt(4, id);

                ps.executeUpdate();

                conn.commit();

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public void hapusData(int id) throws SQLException {

        String sql = "DELETE FROM siswa WHERE id=?";

        try (Connection conn = getConnection()) {

            conn.setAutoCommit(false);

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, id);

                ps.executeUpdate();

                conn.commit();

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }
}
