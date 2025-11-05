public class University extends Organisation {
    private int numberOfStudents;
    private int faculties;

    public University(String name, String location, String category, int numberOfStudents, int faculties) {
        super(name, location, category);
        this.numberOfStudents = numberOfStudents;
        this.faculties = faculties;
    }

    @Override
    public void displayDetails() {
        System.out.println("🎓 University Details:");
        System.out.println("Name: " + name);
        System.out.println("Location: " + location);
        System.out.println("Category: " + category);
        System.out.println("Students Enrolled: " + numberOfStudents);
        System.out.println("Faculties: " + faculties);
        System.out.println("Education Budget Estimate: $" + computeValue(100000));
        System.out.println("----------------------------------");
    }
}

