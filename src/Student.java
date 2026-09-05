

public class Student {


    private final int id;
    private String name;
    private int age;
    private String major;
    private static int counter = 0;


    public Student(String name, int age, String major) {
        setName(name);
        setAge(age);
        setMajor(major);
        this.id = ++counter;
    }


    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {

        return age;
    }

    public String getMajor() {
        return major;
    }


    public void setName(String name) {
        if (!isValidName(name)) {
            throw new IllegalArgumentException("ERROR");
        }
        this.name = name;

    }

    public void setAge(int age) {
        if (!isValidAge(age)) {
            throw new IllegalArgumentException("ERROR");
        }
        this.age = age;

    }

    public void setMajor(String major) {
        if (!isValidMajor(major)) {
            throw new IllegalArgumentException("ERROR");
        }
        this.major = major;


    }

    private boolean isValidAge(int age) {
        return age >= 18;
    }

    private boolean isValidName(String name) {
        return !name.isEmpty();

    }

    private boolean isValidMajor(String major) {
        return !major.isEmpty();
    }

    public void showInfo() {
        System.out.println(id + " " + name + " " + age + " " + major);
    }


}
