public class Main {
    public static void main(String[] args) {
        Company company = new Company("Tech Innovators Ltd", "Nairobi", "Private", 250, 1200000);
        University university = new University("Global Tech University", "Kampala", "Public", 5000, 8);
        NonProfit ngo = new NonProfit("Green Earth Foundation", "Kigali", "Charity", "Environmental Conservation", 80000);

        company.displayDetails();
        university.displayDetails();
        ngo.displayDetails();
    }
}