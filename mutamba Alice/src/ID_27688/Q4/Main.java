package ID_27688.Q4;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Supplier Name:");
        String sName = sc.nextLine();
        System.out.println("Enter Supplier TIN (9 digits):");
        String tin = sc.nextLine();
        System.out.println("Enter Supplier Contact:");
        String contact = sc.nextLine();

        Supplier supplier = new Supplier(sName, tin, contact);

        System.out.println("Enter number of products:");
        int n = sc.nextInt();
        sc.nextLine();
        List<Product> products = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            System.out.println("Product Name:");
            String pname = sc.nextLine();
            System.out.println("Unit Price:");
            double price = sc.nextDouble();
            System.out.println("Quantity:");
            int qty = sc.nextInt();
            sc.nextLine();
            products.add(new Product(pname, price, qty));
        }

        ProcurementReport report = new ProcurementReport("Monthly Procurement Report");

        for(Product p : products) {
            Invoice inv = new Invoice(p.productName, p.getTotal());
            report.addInvoice(inv);
        }

        System.out.println("Total Purchase Amount: $" + report.calculateTotal());
        sc.close();
    }
}