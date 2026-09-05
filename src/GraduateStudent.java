public class GraduateStudent extends Student {

    private String thesisTitle;


    public GraduateStudent(String name, int age, String major, String thesisTitle) {
        super(name, age, major);
        setThesisTitle(thesisTitle);

    }

    public String getThesisTitle() {
        return thesisTitle;
    }

    public void setThesisTitle(String thesisTitle) {
        if (!isValidThesisTitle(thesisTitle)) {
            throw new IllegalArgumentException("ERROR");
        }
        this.thesisTitle = thesisTitle;
    }


    private boolean isValidThesisTitle(String thesisTitle) {
        return !thesisTitle.isEmpty();

    }

    @Override
    public void showInfo() {
        System.out.println(getId() + " " + getName() + " " + getAge() + " " + getMajor() + " " + getThesisTitle());
    }
}

