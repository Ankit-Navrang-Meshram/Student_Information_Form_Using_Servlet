package StudentDBDAO;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import StudentData.StudentEducationDetail;
import StudentData.DBUtil;

public class StudentEducationDetailDAO {

    private static final String DB_NAME = "StudentDatabase";

    // 🔹 Ensure Table Exists
    public static void createTableIfNotExists() {

        String createTableSQL = """
            CREATE TABLE IF NOT EXISTS student_education (
                id INT PRIMARY KEY AUTO_INCREMENT,
                registration_number VARCHAR(50),

                tenth_school VARCHAR(200),
                tenth_percentage DOUBLE,
                tenth_start_year INT,
                tenth_pass_year INT,

                twelfth_school VARCHAR(200),
                twelfth_percentage DOUBLE,
                twelfth_start_year INT,
                twelfth_pass_year INT,

                graduation_college VARCHAR(200),
                graduation_percentage DOUBLE,
                graduation_start_year INT,
                graduation_pass_year INT,
                graduation_backlogs INT,

                pg_university VARCHAR(200),
                pg_percentage DOUBLE,
                pg_start_year INT,
                pg_pass_year INT,

                FOREIGN KEY (registration_number)
                REFERENCES students(registration_number)
                ON DELETE CASCADE
            )
        """;

        try (Connection con = DBUtil.getConnection();
             Statement stmt = con.createStatement()) {

            stmt.executeUpdate("USE " + DB_NAME);
            stmt.executeUpdate(createTableSQL);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 INSERT
    public static boolean addEducationDetail(StudentEducationDetail s) {

        createTableIfNotExists();

        String query = """
            INSERT INTO student_education (
                registration_number,
                tenth_school, tenth_percentage, tenth_start_year, tenth_pass_year,
                twelfth_school, twelfth_percentage, twelfth_start_year, twelfth_pass_year,
                graduation_college, graduation_percentage, graduation_start_year,
                graduation_pass_year, graduation_backlogs,
                pg_university, pg_percentage, pg_start_year, pg_pass_year
            )
            VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)
        """;

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, s.getRegistrationNo());

            ps.setString(2, s.getTenthSchool());
            ps.setDouble(3, s.getTenthPercentage());
            ps.setInt(4, s.getTenthStartYear());
            ps.setInt(5, s.getTenthPassYear());

            ps.setString(6, s.getTwelfthSchool());
            ps.setDouble(7, s.getTwelfthPercentage());
            ps.setInt(8, s.getTwelfthStartYear());
            ps.setInt(9, s.getTwelfthPassYear());

            ps.setString(10, s.getGraduationCollege());
            ps.setDouble(11, s.getGraduationPercentage());
            ps.setInt(12, s.getGraduationStartYear());
            ps.setInt(13, s.getGraduationPassYear());
            ps.setInt(14, s.getGraduationBacklogs());

            ps.setString(15, s.getPgUniversity());
            ps.setDouble(16, s.getPgPercentage());
            ps.setInt(17, s.getPgStartYear());
            ps.setInt(18, s.getPgPassYear());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 🔹 CHECK IF EXISTS
    public static boolean educationExists(String registrationNo) {

        String query = "SELECT id FROM student_education WHERE registration_number = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, registrationNo);
            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 🔹 UPDATE
    public static boolean updateEducationDetail(StudentEducationDetail s) {

        String query = """
            UPDATE student_education SET
                tenth_school=?,
                tenth_percentage=?,
                tenth_start_year=?,
                tenth_pass_year=?,
                twelfth_school=?,
                twelfth_percentage=?,
                twelfth_start_year=?,
                twelfth_pass_year=?,
                graduation_college=?,
                graduation_percentage=?,
                graduation_start_year=?,
                graduation_pass_year=?,
                graduation_backlogs=?,
                pg_university=?,
                pg_percentage=?,
                pg_start_year=?,
                pg_pass_year=?
            WHERE registration_number=?
        """;

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, s.getTenthSchool());
            ps.setDouble(2, s.getTenthPercentage());
            ps.setInt(3, s.getTenthStartYear());
            ps.setInt(4, s.getTenthPassYear());

            ps.setString(5, s.getTwelfthSchool());
            ps.setDouble(6, s.getTwelfthPercentage());
            ps.setInt(7, s.getTwelfthStartYear());
            ps.setInt(8, s.getTwelfthPassYear());

            ps.setString(9, s.getGraduationCollege());
            ps.setDouble(10, s.getGraduationPercentage());
            ps.setInt(11, s.getGraduationStartYear());
            ps.setInt(12, s.getGraduationPassYear());
            ps.setInt(13, s.getGraduationBacklogs());

            ps.setString(14, s.getPgUniversity());
            ps.setDouble(15, s.getPgPercentage());
            ps.setInt(16, s.getPgStartYear());
            ps.setInt(17, s.getPgPassYear());

            ps.setString(18, s.getRegistrationNo());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 🔹 DELETE
    public static boolean deleteEducation(String registrationNo) {

        String query = "DELETE FROM student_education WHERE registration_number=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, registrationNo);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 🔹 GET BY REGISTRATION NUMBER
    public static StudentEducationDetail getEducation(String registrationNo) {

        String query = "SELECT * FROM student_education WHERE registration_number=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, registrationNo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                StudentEducationDetail s = new StudentEducationDetail();

                s.setRegistrationNo(registrationNo);
                s.setTenthSchool(rs.getString("tenth_school"));
                s.setTenthPercentage(rs.getDouble("tenth_percentage"));
                s.setTenthStartYear(rs.getInt("tenth_start_year"));
                s.setTenthPassYear(rs.getInt("tenth_pass_year"));

                s.setTwelfthSchool(rs.getString("twelfth_school"));
                s.setTwelfthPercentage(rs.getDouble("twelfth_percentage"));
                s.setTwelfthStartYear(rs.getInt("twelfth_start_year"));
                s.setTwelfthPassYear(rs.getInt("twelfth_pass_year"));

                s.setGraduationCollege(rs.getString("graduation_college"));
                s.setGraduationPercentage(rs.getDouble("graduation_percentage"));
                s.setGraduationStartYear(rs.getInt("graduation_start_year"));
                s.setGraduationPassYear(rs.getInt("graduation_pass_year"));
                s.setGraduationBacklogs(rs.getInt("graduation_backlogs"));

                s.setPgUniversity(rs.getString("pg_university"));
                s.setPgPercentage(rs.getDouble("pg_percentage"));
                s.setPgStartYear(rs.getInt("pg_start_year"));
                s.setPgPassYear(rs.getInt("pg_pass_year"));

                return s;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // 🔹 GET ALL
    public static List<StudentEducationDetail> getAllEducationDetails() {

        List<StudentEducationDetail> list = new ArrayList<>();

        String query = "SELECT * FROM student_education";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                StudentEducationDetail s = new StudentEducationDetail();

                s.setRegistrationNo(rs.getString("registration_number"));
                s.setTenthSchool(rs.getString("tenth_school"));
                s.setTenthPercentage(rs.getDouble("tenth_percentage"));

                list.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
