 public class Main {
     public static void main(String[] args) {
         Electronics electronics = new Electronics("Laptop", "Prd101",
                 1500, 2);
         Clothing clothing = new Clothing("T-shirt", "PRD102", 50, "large",
                 "Cotton");
         System.out.println("=========ELECTRONICS DETAILS=========");
         electronics.displayInfo();
         System.out.println();
         System.out.println("==========CLOTHING DETAILS=======");
         clothing.displayInfo();
         System.out.println(electronics.productName.contains("Lap"));
         System.out.println(electronics.productCode.startsWith("PRD"));
         System.out.println(electronics.productName.length());


         ProductInterface product1 = new Electronics("Laptop", "PRD101", 1500, 2);
         ProductInterface Product2 = new Clothing("T-Shirt", "PRD102", 50, "large", "Cotton");
         int choice = 1;

         choice = 2;
         switch (choice) {
             case 1:
                 electronics.displayInfo();
                 break;
             case 2:
                 clothing.displayInfo();
                 break;
             case 3:
                 System.out.println("Exit");
                 break;
             default:
                 System.out.println("Wrong choice");

         }
     }
     }

