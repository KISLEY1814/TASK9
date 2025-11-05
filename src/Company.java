public class Company extends Organisation {
    private int employees;
    private double revenue;

    public Company(String name, String location, String category, int employees, double revenue) {
        super(name, location, category);
        this.employees = employees;
        this.revenue = revenue;
    }
