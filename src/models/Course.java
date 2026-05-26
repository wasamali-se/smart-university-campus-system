package models;

import interfaces.Schedulable;
import java.util.ArrayList;

public class Course extends CampusEntity
        implements Schedulable {

    private static final long serialVersionUID = 1L;

    public static int totalCourses = 0;

    private String instructor;
    private String timing;

    private ArrayList<Student> enrolled
            = new ArrayList<>();

    public Course(String id,
                  String name,
                  String loc,
                  String instructor,
                  String timing) {

        super(id, name, loc);

        this.instructor = instructor;
        this.timing = timing;

        totalCourses++;
    }

    public void enrollStudent(Student s) {
        enrolled.add(s);
    }

    public ArrayList<Student> getEnrolled() {
        return enrolled;
    }

    public String getInstructor() {
        return instructor;
    }

    public String getTiming() {
        return timing;
    }

    @Override
    public double calculateOperationalCost() {

        return enrolled.size() * 300.0;
    }

    @Override
    public String generateSchedule() {

        return name
                + " | "
                + instructor
                + " | "
                + timing;
    }

    @Override
    public String toString() {

        return name
                + " | "
                + instructor
                + " | "
                + timing
                + " | Enrolled: "
                + enrolled.size();
    }
}