public class NonProfit extends Organisation {
    private String focusArea;
    private double donationFunds;

    public NonProfit(String name, String location, String category, String focusArea, double donationFunds) {
        super(name, location, category);
        this.focusArea = focusArea;
        this.donationFunds = donationFunds;
    }

}