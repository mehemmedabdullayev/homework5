public class Clothing extends Product{
    private String size;
    private String material;

    public Clothing(String productName, String productCode, double price, String size, String material) {
        super(productName, productCode, price);
        this.size = size;
        this.material = material;
    }
    public double getFinalPrice(){
        return calculateDiscount(7.5);

    }
    @Override
    public void displayInfo(){
        System.out.println("Product name:" + productName);
        System.out.println("Product Code:" + productCode);
        System.out.println("Price:" + price);
        System.out.println("Size:" + size);
        System.out.println("Material:" + material);
        System.out.println("Discount: 7.5" );
        System.out.println("Final Price" + getFinalPrice());
    }
}
