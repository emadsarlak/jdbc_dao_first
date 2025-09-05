import daoimpl.MySQLCustomerDAO;
import daoimpl.MySQLOrderDAO;
import daoimpl.MySQLProductDAO;
import service.CustomerService;
import service.OrderService;
import service.ProductService;
import ui.ConsoleUI;

public class Main {
    public static void main(String[] args) {
        CustomerService customerService = new CustomerService(new MySQLCustomerDAO());
        ProductService productService = new ProductService(new MySQLProductDAO());
        OrderService orderService = new OrderService(new MySQLOrderDAO());

        ConsoleUI ui = new ConsoleUI(customerService, productService, orderService);
        ui.start();
    }
}
