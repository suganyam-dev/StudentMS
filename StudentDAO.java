package Student;

import java.sql.*;

public class StudentDAO {

    // ✅ CREATE
    public void addStudent(Student s) {
        if (s.getAge() < 0 || s.getMarks() < 0 || s.getMarks() > 100) {
            System.out.println("Invalid Age or Marks!");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {
            String query = "INSERT INTO STUDENTS(NAME, AGE, COURSE, MARKS) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, s.getName());
            ps.setInt(2, s.getAge());
            ps.setString(3, s.getCourse());
            ps.setDouble(4, s.getMarks());

            ps.executeUpdate();
            System.out.println("Student Added Successfully");

        } catch (SQLException e) {
            System.out.println("Error adding student!");
        }
    }

    // ✅ READ
    public void viewStudents() {
        try (Connection con = DBConnection.getConnection()) {
            String query = "SELECT * FROM STUDENTS";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(
                        rs.getInt("ID") + " | " +
                        rs.getString("NAME") + " | " +
                        rs.getInt("AGE") + " | " +
                        rs.getString("COURSE") + " | " +
                        rs.getDouble("MARKS")
                );
            }

            if (!found) {
                System.out.println("No records found");
            }

        } catch (SQLException e) {
            System.out.println("Error fetching data!");
        }
    }

    // ✅ UPDATE
    public void updateStudent(int id, double marks) {
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid Marks!");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {
            String query = "UPDATE STUDENTS SET MARKS=? WHERE ID=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, marks);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Updated Successfully");
            } else {
                System.out.println("Student not found");
            }

        } catch (SQLException e) {
            System.out.println("Error updating student!");
        }
    }

    // ✅ DELETE
    public void deleteStudent(int id) {
        try (Connection con = DBConnection.getConnection()) {
            String query = "DELETE FROM STUDENTS WHERE ID=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Deleted Successfully");
            } else {
                System.out.println("Student not found");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting student!");
        }
    }

    // ✅ SEARCH
    public void searchStudent(String name) {
        try (Connection con = DBConnection.getConnection()) {
            String query = "SELECT * FROM STUDENTS WHERE NAME LIKE ?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, "%" + name + "%");
            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(
                        rs.getInt("ID") + " | " +
                        rs.getString("NAME")
                );
            }

            if (!found) {
                System.out.println("No student found");
            }

        } catch (SQLException e) {
            System.out.println("Error searching student!");
        }
    }
}