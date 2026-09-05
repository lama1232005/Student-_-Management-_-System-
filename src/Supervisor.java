import java.util.ArrayList;

public class Supervisor {

    private ArrayList<Student> students = new ArrayList<Student>();


    public void addStudent(Student s) {

        students.add(s);

    }


    public void showStudents() {
        for (int i = 0; i < students.size(); i++) {
            Student currentStudent = students.get(i);
            currentStudent.showInfo();
        }

    }


    public Student searchStudent(int id) {
        for (int i = 0; i < students.size(); i++) {
            Student currentStudent = students.get(i);
            if (id == currentStudent.getId()) {
                return currentStudent;
            }


        }
        return null;
    }


    public boolean deleteStudent(int id) {
        for (int i = 0; i < students.size(); i++) {
            Student currentStudent = students.get(i);
            if (id == currentStudent.getId()) {
                return students.remove(currentStudent);


            }
        }

        return false;

    }

    public boolean updateMajor(int id, String major) {
        for (int i = 0; i < students.size(); i++) {
            Student currentStudent = students.get(i);
            if (id == currentStudent.getId()) {
                currentStudent.setMajor(major);
                return true;

            }
        }

        return false;
    }
}
