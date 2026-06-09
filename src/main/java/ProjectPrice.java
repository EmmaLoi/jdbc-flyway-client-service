public class ProjectPrice {
    private final int name;
    private final int price;

    public ProjectPrice(int name, int price) {
        this.name = name;
        this.price = price;
    }

    public int getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "ProjectPrice{" +
                "name=" + name +
                ", price=" + price +
                '}';
    }
}