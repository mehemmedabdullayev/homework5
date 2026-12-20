public class Product implements ProductInterface {
    protected String productName;
    protected String productCode;
    protected double price;

    public Product(String productName, String productCode, double price) {
        this.productName = productName;
        this.productCode = productCode;
        this.price = price;
    }
    public double calculateDiscount(double discount){
        return price - discount;
    }

    @Override
    public void displayInfo() {
        System.out.println(productName);
        System.out.println(productCode);
        System.out.println(price);
    }
}
