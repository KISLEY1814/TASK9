public class NonProfit extends Organisation {
    private String focusArea;
    private double donationFunds;

    public NonProfit(String name, String location, String category, String focusArea, double donationFunds) {
        super(name, location, category);
        this.focusArea = focusArea;
        this.donationFunds = donationFunds;
    }
        @Override
        public void displayDetails() {
            System.out.println("🤝 Non-Profit Organisation Details:");
            System.out.println("Name: " + name);
            System.out.println("Location: " + location);
            System.out.println("Category: " + category);
            System.out.println("Focus Area: " + focusArea);
            System.out.println("Donation Funds: $" + donationFunds);
            System.out.println("Program Cost Estimate: $" + computeValue(20000));
            System.out.println("----------------------------------");
        }
    }
