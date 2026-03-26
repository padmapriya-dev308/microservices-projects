//import module java.base;
//import com.newservice.demoservice.product.ProductsController;
//
//void main() {
//
//    IO.println("Product Microservice Started (Java 25)");
//
//    var controller = new ProductsController();
//
//    try {
//        controller.createProduct("iPhone", 999.99);
//        controller.createProduct("Laptop", 1200.50);
//        controller.createProduct("Invalid", -10);
//    } catch (Exception e) {
//        IO.println("Error: " + e.getMessage());
//    }
//}