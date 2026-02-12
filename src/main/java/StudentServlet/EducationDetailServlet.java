package StudentServlet;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import StudentData.StudentEducationDetail;
import StudentDBDAO.StudentEducationDetailDAO;
public class EducationDetailServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        StudentEducationDetail s = new StudentEducationDetail();

        s.setRegistrationNo(request.getParameter("registrationNo"));
        s.setTenthSchool(request.getParameter("tenthSchool"));
        s.setTenthPercentage(Double.parseDouble(request.getParameter("tenthPercentage")));
        s.setTenthStartYear(Integer.parseInt(request.getParameter("tenthStartYear")));
        s.setTenthPassYear(Integer.parseInt(request.getParameter("tenthPassYear")));

        s.setTwelfthSchool(request.getParameter("twelfthSchool"));
        s.setTwelfthPercentage(Double.parseDouble(request.getParameter("twelfthPercentage")));
        s.setTwelfthStartYear(Integer.parseInt(request.getParameter("twelfthStartYear")));
        s.setTwelfthPassYear(Integer.parseInt(request.getParameter("twelfthPassYear")));

        s.setGraduationCollege(request.getParameter("graduationCollege"));
        s.setGraduationPercentage(Double.parseDouble(request.getParameter("graduationPercentage")));
        s.setGraduationStartYear(Integer.parseInt(request.getParameter("graduationStartYear")));
        s.setGraduationPassYear(Integer.parseInt(request.getParameter("graduationPassYear")));
        s.setGraduationBacklogs(Integer.parseInt(request.getParameter("graduationBacklogs")));

        s.setPgUniversity(request.getParameter("pgUniversity"));
        
        String pgPercent = request.getParameter("pgPercentage");
        if(pgPercent != null && !pgPercent.isEmpty()) {
            s.setPgPercentage(Double.parseDouble(pgPercent));
        }

        boolean status = StudentEducationDetailDAO.addEducationDetail(s);

        if(status) {
            response.sendRedirect("registrationComplete.html");
        } else {
            response.sendRedirect("error.html");
        }

    }
}
