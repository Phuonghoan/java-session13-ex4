import java.util.ArrayList;
import java.util.Scanner;

interface Manage<T> {
    void add(T item);
    void update(int index, T item);
    void delete(int index);
    void display();
}

class Order {
    private String orderCode;
    private String customerName;

    public Order(String orderCode, String customerName) {
        this.orderCode = orderCode;
        this.customerName = customerName;
    }

    public String getOrderCode() {
        return orderCode;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void displayInfo() {
        System.out.println("Mã đơn hàng: " + orderCode + ", Tên khách hàng: " + customerName);
    }
}

class OrderManager implements Manage<Order> {
    private ArrayList<Order> orders = new ArrayList<>();

    @Override
    public void add(Order item) {
        orders.add(item);
        System.out.println("Đơn hàng đã được thêm thành công.");
    }

    @Override
    public void update(int index, Order item) {
        if (index >= 0 && index < orders.size()) {
            orders.set(index, item);
            System.out.println("Đơn hàng đã được sửa thành công.");
        } else {
            System.out.println("Không tìm thấy đơn hàng cần sửa.");
        }
    }

    @Override
    public void delete(int index) {
        if (index >= 0 && index < orders.size()) {
            orders.remove(index);
            System.out.println("Đơn hàng đã được xóa thành công.");
        } else {
            System.out.println("Không tìm thấy đơn hàng cần xóa.");
        }
    }

    @Override
    public void display() {
        if (orders.isEmpty()) {
            System.out.println("Danh sách đơn hàng đang trống.");
        } else {
            for (int i = 0; i < orders.size(); i++) {
                System.out.print((i + 1) + ". ");
                orders.get(i).displayInfo();
            }
        }
    }

    public int findByOrderCode(String orderCode) {
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getOrderCode().equalsIgnoreCase(orderCode)) {
                return i;
            }
        }
        return -1;
    }
}

public class OrderManagement {
    static Scanner scanner = new Scanner(System.in);
    static OrderManager manager = new OrderManager();

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("*************** MENU QUẢN LÝ ĐƠN HÀNG ***************");
            System.out.println("1. Thêm đơn hàng");
            System.out.println("2. Sửa đơn hàng");
            System.out.println("3. Xóa đơn hàng");
            System.out.println("4. Hiển thị danh sách đơn hàng");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addOrder();
                    break;

                case 2:
                    updateOrder();
                    break;

                case 3:
                    deleteOrder();
                    break;

                case 4:
                    manager.display();
                    break;

                case 5:
                    System.out.println("Kết thúc chương trình.");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }

            System.out.println();

        } while (choice != 5);
    }

    public static void addOrder() {
        String orderCode;
        String customerName;

        do {
            System.out.print("Nhập mã đơn hàng: ");
            orderCode = scanner.nextLine();

            if (orderCode.trim().isEmpty()) {
                System.out.println("Vui lòng ko để trống !");
            }
        } while (orderCode.trim().isEmpty());

        do {
            System.out.print("Nhập tên khách hàng: ");
            customerName = scanner.nextLine();

            if (customerName.trim().isEmpty()) {
                System.out.println("Vui lòng ko để trống !");
            }
        } while (customerName.trim().isEmpty());

        Order order = new Order(orderCode, customerName);
        manager.add(order);
    }

    public static void updateOrder() {
        manager.display();

        System.out.print("Nhập mã đơn hàng cần sửa: ");
        String orderCode = scanner.nextLine();

        int index = manager.findByOrderCode(orderCode);

        if (index == -1) {
            System.out.println("Không tìm thấy đơn hàng cần sửa.");
            return;
        }

        String newOrderCode;
        String newCustomerName;

        do {
            System.out.print("Nhập mã đơn hàng mới: ");
            newOrderCode = scanner.nextLine();

            if (newOrderCode.trim().isEmpty()) {
                System.out.println("Vui lòng ko để trống !");
            }
        } while (newOrderCode.trim().isEmpty());

        do {
            System.out.print("Nhập tên khách hàng mới: ");
            newCustomerName = scanner.nextLine();

            if (newCustomerName.trim().isEmpty()) {
                System.out.println("Vui lòng ko để trống !");
            }
        } while (newCustomerName.trim().isEmpty());

        Order newOrder = new Order(newOrderCode, newCustomerName);
        manager.update(index, newOrder);
    }

    public static void deleteOrder() {
        manager.display();

        System.out.print("Nhập mã đơn hàng cần xóa: ");
        String orderCode = scanner.nextLine();

        int index = manager.findByOrderCode(orderCode);

        if (index == -1) {
            System.out.println("Không tìm thấy đơn hàng cần xóa.");
            return;
        }

        manager.delete(index);
    }
}