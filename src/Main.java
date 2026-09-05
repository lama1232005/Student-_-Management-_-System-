import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        int age;
        int id;
        int amount;
        String name;
        String major;
        String thesisTitle;
        Scanner sc = new Scanner(System.in);
        boolean isOUT = false;
        String press;
        Supervisor batikh = new Supervisor();
        while (!isOUT) {
            System.out.println("------------------------------------");
            System.out.println("welcome to student management system");
            System.out.println(" 1. ADD STUDENT ");
            System.out.println(" 2. ADD GRADUATE STUDENT");
            System.out.println(" 3. SHOW STUDENTS");
            System.out.println(" 4. SEARCH A STUDENT");
            System.out.println(" 5. DELETE A STUDENT");
            System.out.println(" 6. UPDATE A STUDENT ");
            System.out.println(" 7. EXIT ");
            System.out.println("enter what do you want to do");
            press = sc.nextLine();
            switch (press) {
                case "1":
                    System.out.println("enter how many students do you want to add");
                    amount = sc.nextInt();
                    sc.nextLine();
                    System.out.println("enter the student's info ");
                    System.out.println("___________________________________________");
                    for (int i = 0; i < amount; i++) {
                        name = sc.nextLine();
                        age = sc.nextInt();
                        sc.nextLine();
                        major = sc.nextLine();
                        try {
                            Student student = new Student(name, age, major);
                            batikh.addStudent(student);
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    break;
                case "2":
                    System.out.println("enter how many students do you want to add");
                    amount = sc.nextInt();
                    sc.nextLine();
                    System.out.println("enter the student's info ");
                    System.out.println("___________________________________________");
                    for (int i = 0; i < amount; i++) {
                        name = sc.nextLine();
                        age = sc.nextInt();
                        sc.nextLine();
                        major = sc.nextLine();
                        thesisTitle = sc.nextLine();
                        try {
                            Student student = new GraduateStudent(name, age, major, thesisTitle);
                            batikh.addStudent(student);
                            System.out.println("ADDED: " + student.getName());
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    break;


                case "3":
                    batikh.showStudents();
                    break;

                case "4":
                    System.out.println("enter the id of the student you want:");
                    id = sc.nextInt();
                    sc.nextLine();
                    Student foundStudent = batikh.searchStudent(id);
                    if (foundStudent != null) {
                        foundStudent.showInfo();
                    } else {
                        System.out.println("!NOT FOUND");
                    }
                    break;
                case "5":
                    System.out.println("enter the id of the student you want to remove ");
                    System.out.println("_______________________________________________");
                    id = sc.nextInt();
                    sc.nextLine();
                    String answer;
                    Student foundedStudent = batikh.searchStudent(id);
                    if (foundedStudent != null) {
                        System.out.println("these are the details of the student, are you sure you want to delete this student?");
                        foundedStudent.showInfo();
                        answer = sc.nextLine();
                        if (answer.toLowerCase().equals("yes")) {
                            boolean deleted = batikh.deleteStudent(id);
                            if (deleted) {
                                System.out.println("the student has been deleted ");
                            }

                        } else {
                            System.out.println("this user will not be deleted");
                        }
                    } else {
                        System.out.println("SORRY the student you called is not found please try again later");
                    }

                    break;
                case "6":
                    System.out.println("which of your students do you want to change his/her major ? enter the id please");
                    System.out.println("___________________________________________________________________________");
                    id = sc.nextInt();
                    System.out.println("okay now choose the new major : ");
                    System.out.println("________________________________");
                    sc.nextLine();
                    major = sc.nextLine();
                    Student studentToUpdate = batikh.searchStudent(id);
                    if (studentToUpdate != null) {
                        System.out.println("these are the details of the student, are you sure you want to update this student?");
                        studentToUpdate.showInfo();
                        answer = sc.nextLine();
                        if (answer.toLowerCase().equals("yes")) {
                            try {
                                boolean updateStudent = batikh.updateMajor(id, major);
                                if (updateStudent) {
                                    System.out.println("the student has been updated");
                                }

                            } catch (IllegalArgumentException e) {
                                System.out.println(e.getMessage());

                            }
                        } else {
                            System.out.println("updating process cancelled");
                        }
                    } else {
                        System.out.println("SORRY the student you called is not found please try again later");
                    }

                    break;

                case "7":
                    isOUT = true;


            }


        }
        System.out.println("THANK YOU FOR USING OUR SYSTEM ");


    }
}