package test.java.com.miniproject.sms.dao;

import com.miniproject.sms.dao.StudentDao;
import com.miniproject.sms.model.Student;

import java.util.List;

public class StudentDaoTest {
    public static void main(String[] args) {
        StudentDao studentDao = new StudentDao("jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1", "sa", "");
        studentDao.addStudent(new Student("Test User", 21, "Math"));

        List<Student> students = studentDao.getAllStudents();
        if (students.isEmpty()) {
            throw new IllegalStateException("Student list should not be empty");
        }

        Student created = students.get(0);
        studentDao.updateStudent(new Student(created.getId(), "Updated User", 22, "Physics"));
        studentDao.deleteStudent(created.getId());
    }
}
