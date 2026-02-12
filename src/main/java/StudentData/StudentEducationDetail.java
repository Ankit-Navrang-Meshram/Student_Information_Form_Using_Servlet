package StudentData;

public class StudentEducationDetail {

    private String registrationNo;

    private String tenthSchool;
    private double tenthPercentage;
    private int tenthStartYear;
    private int tenthPassYear;

    private String twelfthSchool;
    private double twelfthPercentage;
    private int twelfthStartYear;
    private int twelfthPassYear;

    private String graduationCollege;
    private double graduationPercentage;
    private int graduationStartYear;
    private int graduationPassYear;
    private int graduationBacklogs;

    private String pgUniversity;
    private double pgPercentage;
    private int pgStartYear;
    private int pgPassYear;

    // 🔹 Default Constructor
    public StudentEducationDetail() {
    }

    // 🔹 Parameterized Constructor
    public StudentEducationDetail(String registrationNo,
                                  String tenthSchool, double tenthPercentage, int tenthStartYear, int tenthPassYear,
                                  String twelfthSchool, double twelfthPercentage, int twelfthStartYear, int twelfthPassYear,
                                  String graduationCollege, double graduationPercentage, int graduationStartYear,
                                  int graduationPassYear, int graduationBacklogs,
                                  String pgUniversity, double pgPercentage, int pgStartYear, int pgPassYear) {

        this.registrationNo = registrationNo;

        this.tenthSchool = tenthSchool;
        this.tenthPercentage = tenthPercentage;
        this.tenthStartYear = tenthStartYear;
        this.tenthPassYear = tenthPassYear;

        this.twelfthSchool = twelfthSchool;
        this.twelfthPercentage = twelfthPercentage;
        this.twelfthStartYear = twelfthStartYear;
        this.twelfthPassYear = twelfthPassYear;

        this.graduationCollege = graduationCollege;
        this.graduationPercentage = graduationPercentage;
        this.graduationStartYear = graduationStartYear;
        this.graduationPassYear = graduationPassYear;
        this.graduationBacklogs = graduationBacklogs;

        this.pgUniversity = pgUniversity;
        this.pgPercentage = pgPercentage;
        this.pgStartYear = pgStartYear;
        this.pgPassYear = pgPassYear;
    }

    // 🔹 Getters and Setters

    public String getRegistrationNo() {
        return registrationNo;
    }

    public void setRegistrationNo(String registrationNo) {
        this.registrationNo = registrationNo;
    }

    public String getTenthSchool() {
        return tenthSchool;
    }

    public void setTenthSchool(String tenthSchool) {
        this.tenthSchool = tenthSchool;
    }

    public double getTenthPercentage() {
        return tenthPercentage;
    }

    public void setTenthPercentage(double tenthPercentage) {
        this.tenthPercentage = tenthPercentage;
    }

    public int getTenthStartYear() {
        return tenthStartYear;
    }

    public void setTenthStartYear(int tenthStartYear) {
        this.tenthStartYear = tenthStartYear;
    }

    public int getTenthPassYear() {
        return tenthPassYear;
    }

    public void setTenthPassYear(int tenthPassYear) {
        this.tenthPassYear = tenthPassYear;
    }

    public String getTwelfthSchool() {
        return twelfthSchool;
    }

    public void setTwelfthSchool(String twelfthSchool) {
        this.twelfthSchool = twelfthSchool;
    }

    public double getTwelfthPercentage() {
        return twelfthPercentage;
    }

    public void setTwelfthPercentage(double twelfthPercentage) {
        this.twelfthPercentage = twelfthPercentage;
    }

    public int getTwelfthStartYear() {
        return twelfthStartYear;
    }

    public void setTwelfthStartYear(int twelfthStartYear) {
        this.twelfthStartYear = twelfthStartYear;
    }

    public int getTwelfthPassYear() {
        return twelfthPassYear;
    }

    public void setTwelfthPassYear(int twelfthPassYear) {
        this.twelfthPassYear = twelfthPassYear;
    }

    public String getGraduationCollege() {
        return graduationCollege;
    }

    public void setGraduationCollege(String graduationCollege) {
        this.graduationCollege = graduationCollege;
    }

    public double getGraduationPercentage() {
        return graduationPercentage;
    }

    public void setGraduationPercentage(double graduationPercentage) {
        this.graduationPercentage = graduationPercentage;
    }

    public int getGraduationStartYear() {
        return graduationStartYear;
    }

    public void setGraduationStartYear(int graduationStartYear) {
        this.graduationStartYear = graduationStartYear;
    }

    public int getGraduationPassYear() {
        return graduationPassYear;
    }

    public void setGraduationPassYear(int graduationPassYear) {
        this.graduationPassYear = graduationPassYear;
    }

    public int getGraduationBacklogs() {
        return graduationBacklogs;
    }

    public void setGraduationBacklogs(int graduationBacklogs) {
        this.graduationBacklogs = graduationBacklogs;
    }

    public String getPgUniversity() {
        return pgUniversity;
    }

    public void setPgUniversity(String pgUniversity) {
        this.pgUniversity = pgUniversity;
    }

    public double getPgPercentage() {
        return pgPercentage;
    }

    public void setPgPercentage(double pgPercentage) {
        this.pgPercentage = pgPercentage;
    }

    public int getPgStartYear() {
        return pgStartYear;
    }

    public void setPgStartYear(int pgStartYear) {
        this.pgStartYear = pgStartYear;
    }

    public int getPgPassYear() {
        return pgPassYear;
    }

    public void setPgPassYear(int pgPassYear) {
        this.pgPassYear = pgPassYear;
    }

    // 🔹 toString() for debugging
    @Override
    public String toString() {
        return "StudentEducationDetail{" +
                "registrationNo='" + registrationNo + '\'' +
                ", tenthSchool='" + tenthSchool + '\'' +
                ", tenthPercentage=" + tenthPercentage +
                ", tenthStartYear=" + tenthStartYear +
                ", tenthPassYear=" + tenthPassYear +
                ", twelfthSchool='" + twelfthSchool + '\'' +
                ", twelfthPercentage=" + twelfthPercentage +
                ", twelfthStartYear=" + twelfthStartYear +
                ", twelfthPassYear=" + twelfthPassYear +
                ", graduationCollege='" + graduationCollege + '\'' +
                ", graduationPercentage=" + graduationPercentage +
                ", graduationStartYear=" + graduationStartYear +
                ", graduationPassYear=" + graduationPassYear +
                ", graduationBacklogs=" + graduationBacklogs +
                ", pgUniversity='" + pgUniversity + '\'' +
                ", pgPercentage=" + pgPercentage +
                ", pgStartYear=" + pgStartYear +
                ", pgPassYear=" + pgPassYear +
                '}';
    }
}
