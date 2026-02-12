package StudentDBDAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import StudentData.Student;
import StudentData.DBUtil;

public class StudentDAO {

//    // Database credentials
//    private String jdbcURL = "jdbc:mysql://localhost:3306/StudentDatabase";
//    private String jdbcUsername = "root";
//    private String jdbcPassword = "ankit@02";  // change if needed

    // SQL Queries
    private static final String INSERT_STUDENT_SQL = 
        "INSERT INTO students (first_name, last_name, personal_email, registration_number, college_email, phone_number) VALUES (?, ?, ?, ?, ?, ?)";

    private static final String SELECT_STUDENT_BY_REGNO = 
        "SELECT * FROM students WHERE registration_number = ?";

    private static final String SELECT_ALL_STUDENTS = 
        "SELECT * FROM students";

    // Database connection method
//    protected Connection DBUtil.getConnection() {
//        Connection connection = null;
//        String jdbcURL = "jdbc:mysql://localhost:3306/StudentDatabase?useSSL=false&serverTimezone=UTC";
//        String jdbcUsername = "root";
//        String jdbcPassword = "ankit@02";
//
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            connection = DriverManager.DBUtil.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
//        } catch (ClassNotFoundException e) {
//            System.err.println("MySQL Driver not found! Make sure mysql-connector-j is in WEB-INF/lib");
//            e.printStackTrace();
//        } catch (SQLException e) {
//            System.err.println("Database connection failed. Check: URL, user, password, DB exists?");
//            e.printStackTrace();
//        }
//        
//        return connection;
//    }

    // Insert student
    public boolean insertStudent(Student student) {
        boolean rowInserted = false;

        try (Connection connection = DBUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_STUDENT_SQL)) {

            preparedStatement.setString(1, student.getFirstName());
            preparedStatement.setString(2, student.getLastName());
            preparedStatement.setString(3, student.getPersonalEmail());
            preparedStatement.setString(4, student.getRegistrationNumber());
            preparedStatement.setString(5, student.getCollegeEmail());
            preparedStatement.setString(6, student.getPhoneNumber());

            rowInserted = preparedStatement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rowInserted;
    }

    // Select student by registration number
    public Student selectStudent(String registrationNumber) {
        Student student = null;

        try (Connection connection = DBUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_STUDENT_BY_REGNO)) {

            preparedStatement.setString(1, registrationNumber);
            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {
                String firstName = rs.getString("first_name");
                String lastName = rs.getString("last_name");
                String personalEmail = rs.getString("personal_email");
                String collegeEmail = rs.getString("college_email");
                String phoneNumber = rs.getString("phone_number");

                student = new Student();
                student.setFirstName(firstName);
                student.setLastName(lastName);
                student.setPersonalEmail(personalEmail);
                student.setRegistrationNumber(registrationNumber);
                student.setCollegeEmail(collegeEmail);
                student.setPhoneNumber(phoneNumber);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return student;
    }

    // Select all students
    public ArrayList<Student> selectAllStudents() {
        ArrayList<Student> students = new ArrayList<>();

        try (Connection connection = DBUtil.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_STUDENTS)) {

            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {
                Student student = new Student();
                student.setFirstName(rs.getString("first_name"));
                student.setLastName(rs.getString("last_name"));
                student.setPersonalEmail(rs.getString("personal_email"));
                student.setRegistrationNumber(rs.getString("registration_number"));
                student.setCollegeEmail(rs.getString("college_email"));
                student.setPhoneNumber(rs.getString("phone_number"));

                students.add(student);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return students;
    }
    
 // Method to create table if not exists
    private void createTableIfNotExists() {

        String createTableSQL = "CREATE TABLE IF NOT EXISTS students ("
                + "first_name VARCHAR(100),"
                + "last_name VARCHAR(100),"
                + "personal_email VARCHAR(150),"
                + "registration_number VARCHAR(50) PRIMARY KEY,"
                + "college_email VARCHAR(150),"
                + "phone_number VARCHAR(20)"
                + ")";

        try (Connection connection = DBUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(createTableSQL)) {

            statement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void useStudentDB() {

        String useDB = "use StudentDatabase";

        try (Connection connection = DBUtil.getConnection();
             java.sql.Statement statement = connection.createStatement()) {

            statement.execute(useDB);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    
    public boolean insertIfNotExists(Student student) {

        boolean inserted = false;
        
        useStudentDB();
        // 1️⃣ Ensure table exists
        createTableIfNotExists();

        String checkStudentSQL = "SELECT registration_number FROM students WHERE registration_number = ?";

        try (Connection connection = DBUtil.getConnection();
             PreparedStatement checkStmt = connection.prepareStatement(checkStudentSQL)) {

            // 2️⃣ Check if student exists
            checkStmt.setString(1, student.getRegistrationNumber());
            ResultSet rs = checkStmt.executeQuery();

            if (!rs.next()) {
                // 3️⃣ If NOT exists → Insert
                inserted = insertStudent(student);
            } else {
                System.out.println("Student already exists with registration number: "
                        + student.getRegistrationNumber());
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return inserted;
    }


    
}
