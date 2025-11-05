public abstract class Organisation {
    protected String name;
    protected String location;
    protected String category;

    public Organisation(String name, String location, String category) {
        this.name = name;
        this.location = location;
        this.category = category;
    }
}