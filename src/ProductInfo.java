public class ProductInfo {
    private final String name;
    private final double price;
    private final String description;
    private final double rating;

    public ProductInfo(String name, double price, String description, double rating) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.rating = rating;
    }

    @Override
    public String toString() {
        return String.format("ProductInfo{name='%s', price=%.2f, description='%s', rating=%.1f}",
                name, price, description, rating);
    }
}