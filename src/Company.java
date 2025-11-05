public class Company extends Organisation {
    private int employees;
    private double revenue;

    public Company(String name, String location, String category, int employees, double revenue) {
        super(name, location, category);
        this.employees = employees;
        this.revenue = revenue;
    }
    @Override
    public void displayDetails() {
        System.out.println("🏢 Company Details:");
        System.out.println("Name: " + name);
        System.out.println("Location: " + location);
        System.out.println("Category: " + category);
        System.out.println("Employees: " + employees);
        System.out.println("Annual Revenue: $" + revenue);
        System.out.println("Operational Cost Estimate: $" + computeValue(50000));
        System.out.println("----------------------------------");
    }
}