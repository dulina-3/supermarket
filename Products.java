public class Products {
    private String productId;
    private String productname;
    private int amount;
    private double price;

    public Products(String productId, String productname, int amount, double price) {
        this.productId = productId;
        this.productname = productname;
        this.amount = amount;
        this.price = price;
    }

    public String getProductId() {
        return productId;
    }

    public String getProductname() {
        return productname;
    }

    public int getAmount() {
        return amount;
    }

    public double getPrice() {
        return price;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }
}
