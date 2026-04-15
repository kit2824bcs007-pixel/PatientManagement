import java.sql.*;
import java.util.*;

public class PatientDAO {

    // Add Patient
    public void addPatient(Patient p) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO patients(name, age, gender, disease, contact) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, p.getName());
            ps.setInt(2, p.getAge());
            ps.setString(3, p.getGender());
            ps.setString(4, p.getDisease());
            ps.setString(5, p.getContact());

            ps.executeUpdate();
            System.out.println("Patient Added Successfully");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // View Patients
    public void viewPatients() {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM patients";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("name") + " " +
                                rs.getInt("age") + " " +
                                rs.getString("gender") + " " +
                                rs.getString("disease") + " " +
                                rs.getString("contact"));
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Update Patient
    public void updatePatient(int id, String disease) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "UPDATE patients SET disease=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, disease);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Patient Updated");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // Delete Patient
    public void deletePatient(int id) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "DELETE FROM patients WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            ps.executeUpdate();
            System.out.println("Patient Deleted");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
