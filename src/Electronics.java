public class Electronics extends Product {
    private int warrantyYears;


    public Electronics(String productName, String productCode, double price, int warrantyYears){
        super(productName,productCode,price);
        this.warrantyYears=warrantyYears;

    }
    public double getFinalPrice(){
        return calculateDiscount(150);
    }
    public void displayInfo(){
        System.out.println("Product Name:" + productName);
        System.out.println("Product Code:" + productCode);
        System.out.println("price:" + price);
        System.out.println("Warranty:" + warrantyYears);
        System.out.println("Discount: 150.0");
        System.out.println("Final Price:" + getFinalPrice());
    }
}
