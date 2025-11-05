public class University extends Organisation {
    private int numberOfStudents;
    private int faculties;

    public University(String name, String location, String category, int numberOfStudents, int faculties) {
        super(name, location, category);
        this.numberOfStudents = numberOfStudents;
        this.faculties = faculties;
    }


}
