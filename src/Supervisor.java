import java.util.ArrayList;

public class Supervisor {

    private ArrayList<Student> students = new ArrayList<Student>();


    public void addStudent(Student s) {
        for (int i = 0; i < students.size(); i++) {
            students.add(s);
        }
    }


    public void showStudents() {
        for (int i = 0; i < students.size(); i++) {
            Student currentStudent = students.get(i);
            System.out.println(currentStudent.getId() + " " + currentStudent.getName() + " "
                    + currentStudent.getAge() + " "
                    + currentStudent.getMajor());
        }

    }


    public void searchStudent(int id) {
        boolean isFound = false;
        for (int i = 0; i < students.size(); i++) {
            Student currentStudent = students.get(i);
            if (id == currentStudent.getId()) {
                System.out.println(currentStudent.getId() + " " +
                        currentStudent.getName() + " "
                        + currentStudent.getAge() + " "
                        + currentStudent.getMajor()
                );
                isFound = true;
                break;

            }

        }
        if (!isFound) {
            System.out.println("NOT FOUND!");
        }

    }

    public void deleteStudent(int id) {
        boolean isFound = false;
        for (int i = 0; i < students.size(); i++) {
            Student currentStudent = students.get(i);
            if (id == currentStudent.getId()) {
                students.remove(currentStudent);
                isFound = true;
                break;
            }
        }
        if (!isFound) {
            System.out.println("the student you are searching for is not found !");

        }


    }

    public void updateMajor(int id, String major) {
        boolean isFound = false;
        for (int i = 0; i < students.size(); i++) {
            Student currentStudent = students.get(i);
            if (id == currentStudent.getId()) {
                currentStudent.setMajor(major);
                isFound = true;
                break;
            }
        }
        if (!isFound) {
            System.out.println("this student in not found ");
        }
    }


}
