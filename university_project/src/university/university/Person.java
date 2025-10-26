package university.university;

public class Person {
    protected String fullName;

    public Person(String fullName) {
        this.fullName = fullName;
    }

    public void showInfo() {
        System.out.println("Інформація про особу: " + fullName);
    }

    public String getFullName() {
        return fullName;
    }
}

