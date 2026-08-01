import java.util.Scanner;

class Product {

    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}

class Demo148 {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        Product p[] = new Product[5];

        p[0] = new Product(1, "Laptop", 55000);
        p[1] = new Product(2, "Mobile", 18000);
        p[2] = new Product(3, "Headphone", 2500);
        p[3] = new Product(4, "Keyboard", 1200);
        p[4] = new Product(5, "Mouse", 700);

        System.out.println("=================================");
        System.out.println("       ONLINE SHOP");
        System.out.println("=================================");

        System.out.println("1. Laptop      ₹55000");
        System.out.println("2. Mobile      ₹18000");
        System.out.println("3. Headphone   ₹2500");
        System.out.println("4. Keyboard    ₹1200");
        System.out.println("5. Mouse       ₹700");
        System.out.println("=================================");

        System.out.print("Enter Customer Name : ");
        String customer = sc.nextLine();

        System.out.print("Enter Product Number : ");
        int choice = sc.nextInt();

        System.out.print("Enter Quantity : ");
        int qty = sc.nextInt();

        String productName = "";
        double price = 0;

        switch(choice) {

            case 1:
                productName = p[0].name;
                price = p[0].price;
                break;

            case 2:
                productName = p[1].name;
                price = p[1].price;
                break;

            case 3:
                productName = p[2].name;
                price = p[2].price;
                break;

            case 4:
                productName = p[3].name;
                price = p[3].price;
                break;

            case 5:
                productName = p[4].name;
                price = p[4].price;
                break;

            default:
                System.out.println("Invalid Product...");
                return;
        }

        double total = price * qty;

        double discount = 0;

        if(total >= 50000)
            discount = 5000;

        else if(total >= 30000)
            discount = 3000;

        else if(total >= 15000)
            discount = 1500;

        else if(total >= 5000)
            discount = 500;

        double afterDiscount = total - discount;

        double gst = afterDiscount * 18 / 100;

        double finalBill = afterDiscount + gst;

        System.out.println();
        System.out.println("=================================");
        System.out.println("          SHOPPING BILL");
        System.out.println("=================================");

        System.out.println("Customer : " + customer);
        System.out.println("Product  : " + productName);
        System.out.println("Price    : ₹" + price);
        System.out.println("Quantity : " + qty);

        System.out.println("---------------------------------");
        System.out.println("Total       : ₹" + total);
        System.out.println("Discount    : ₹" + discount);
        System.out.println("GST (18%)   : ₹" + gst);
        System.out.println("---------------------------------");
        System.out.println("Final Bill  : ₹" + finalBill);
        System.out.println("---------------------------------");

        System.out.println("Thank You For Shopping");
        System.out.println("Visit Again...");
    }
}