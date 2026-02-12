package StudentServlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import StudentData.Student;
import StudentDBDAO.StudentDAO;

public class PersonalDetail extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // 1️⃣ Get form parameters
        String firstName = req.getParameter("firstName");
        String lastName = req.getParameter("lastName");
        String personalEmail = req.getParameter("personalEmail");
        String registrationNo = req.getParameter("registrationNo");
        String collegeEmail = req.getParameter("collegeEmail");
        String phoneNumber = req.getParameter("phoneNumber");

        // 2️⃣ Create Student object
        Student student = new Student();
        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setPersonalEmail(personalEmail);
        student.setRegistrationNumber(registrationNo);
        student.setCollegeEmail(collegeEmail);
        student.setPhoneNumber(phoneNumber);

        // 3️⃣ Insert into database using DAO
        StudentDAO studentDAO = new StudentDAO();
        boolean isInserted = studentDAO.insertIfNotExists(student);

        // 4️⃣ Redirect to next page if successful
        if (isInserted) {
            res.sendRedirect("educationDetails.html");
        } else {
            res.getWriter().println("Error inserting student data.");
        }
    }
}
