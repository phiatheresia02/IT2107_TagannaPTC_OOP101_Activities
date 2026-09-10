import java.util.Scanner;

class CanteenOrderingSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] items = {"Fries", "Shawarma", "Nachos", "Donut", "Hotdog", "Waffle", "Iced Tea"};
        double[] prices = {45, 90, 70, 35, 50, 55, 30};

        int totalQty = 0;
        double totalBeforeDiscount = 0;
        double totalDiscount = 0;

        char again;

        do {
            System.out.println("\n===== M E N U =====");
            for (int i = 0; i < items.length; i++) {
                System.out.printf("%d. %-10s - Php %.2f\n", (i + 1), items[i], prices[i]);
            }

            System.out.print("\nEnter item number: ");
            int itemNum = sc.nextInt();

            System.out.print("Enter quantity (1-10): ");
            int qty = sc.nextInt();

            if (itemNum < 1 || itemNum > items.length || qty < 1 || qty > 10) {
                System.out.println("\nInvalid order! Please enter a valid item and quantity.");
            } else {
                System.out.print("Are you a student? (Y/N): ");
                char student = sc.next().toUpperCase().charAt(0);

                double subtotal = prices[itemNum - 1] * qty;
                double discount = 0;

                if (student == 'Y' && subtotal >= 500) {
                    discount = subtotal * 0.15;
                } else if (student == 'Y') {
                    discount = subtotal * 0.10;
                } else if (subtotal >= 500) {
                    discount = subtotal * 0.05;
                }

                double orderTotal = subtotal - discount;

                System.out.printf("\nSubtotal: Php %.2f\n", subtotal);
                System.out.printf("Discount: Php %.2f\n", discount);
                System.out.printf("Order total: Php %.2f\n", orderTotal);

                totalQty += qty;
                totalBeforeDiscount += subtotal;
                totalDiscount += discount;
            }

            System.out.print("\nDo you want to order again? (Y/N): ");
            again = sc.next().toUpperCase().charAt(0);

        } while (again == 'Y');

        double finalAmount = totalBeforeDiscount - totalDiscount;

        System.out.println("\n===== ORDER SUMMARY =====");
        System.out.println("Total items: " + totalQty);
        System.out.printf("Total before discount: Php %.2f\n", totalBeforeDiscount);
        System.out.printf("Total discount: Php %.2f\n", totalDiscount);
        System.out.printf("Final amount: Php %.2f\n", finalAmount);
        System.out.println("Thank you for ordering!");
    }
}
