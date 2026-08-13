import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        int age;
        int id;
        int amount;
        String name;
        String major;
        Scanner sc = new Scanner(System.in);
        boolean isOUT = false;
        String press;
        Supervisor batikh = new Supervisor();
        while (!isOUT) {
            System.out.println("------------------------------------");
            System.out.println("welcome to student management system");
            System.out.println(" 1. ADD STUDENT ");
            System.out.println(" 2. SHOW STUDENTS");
            System.out.println(" 3. SEARCH A STUDENT");
            System.out.println(" 4. DELETE A STUDENT");
            System.out.println(" 5. UPDATE A STUDENT ");
            System.out.println(" 6. EXIT ");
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
                    batikh.showStudents();
                    break;

                case "3":
                    System.out.println("enter the id of the student you want:");
                    id = sc.nextInt();
                    sc.nextLine();
                    batikh.searchStudent(id);
                    break;
                case "4":
                    System.out.println("enter the id of the student you want to remove ");
                    System.out.println("_______________________________________________");
                    id = sc.nextInt();
                    sc.nextLine();
                    batikh.deleteStudent(id);
                    break;
                case "5":
                    System.out.println("wich of your students do you want to change his major ? enter the id please");
                    System.out.println("___________________________________________________________________________");
                    id = sc.nextInt();
                    System.out.println("okay now choose the new major : ");
                    System.out.println("________________________________");
                    sc.nextLine();
                    major = sc.nextLine();
                    try {
                        batikh.updateMajor(id, major);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());

                    }
                    break;

                case "6":
                    isOUT = true;


            }


        }
        System.out.println("THANK YOU FOR USING OUR SYSTEM ");


    }
}