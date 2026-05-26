package models;

import interfaces.Reportable;
import java.util.ArrayList;

public class Department extends AcademicUnit implements Reportable {

    private static final long serialVersionUID = 1L;

    private ArrayList<Course> courses = new ArrayList<>();

    public Department(String id, String name, String loc, int students) {
        super(id, name, loc, students, 10);
    }

    public void addCourse(Course c) {
        courses.add(c);
    }

    public ArrayList<Course> getCourses() {
        return courses;
    }

    @Override
    public String generateReport() {
        return "Department : " + name
                + "\nStudents   : " + numStudents
                + "\nCourses    : " + courses.size()
                + "\nOp. Cost   : $" + String.format("%.0f", calculateOperationalCost());
    }

    @Override
    public String toString() {
        return name + " | Students: " + numStudents + " | Courses: " + courses.size();
    }
}