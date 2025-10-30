package lab3.Discipline;

import lab3.Exceptions.DuplicateCourseException;
import lab3.Exceptions.NotFoundException;

import java.util.ArrayList;
import java.util.List;

public class CourseManagementSystem {
    private final List<Course> courses;

    public CourseManagementSystem() {
        this.courses = new ArrayList<>();
    }

    public Course createCourse(String courseName) throws DuplicateCourseException {
        boolean exists = courses.stream()
                .anyMatch(c -> c.getCourseName().equalsIgnoreCase(courseName));

        if (exists) {
            throw new DuplicateCourseException("Курс з назвою '" + courseName + "' вже існує.");
        }

        Course newCourse = new Course(courseName);
        courses.add(newCourse);
        System.out.println("Створено курс: " + courseName);
        return newCourse;
    }

    public Course getCourse(String courseName) {
        return courses.stream()
                .filter(c -> c.getCourseName().equalsIgnoreCase(courseName))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Курс '" + courseName + "' не знайдено."));
    }
}