import java.util.Scanner;

public class sumthing {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int sum = 0;
        int count = 0;

        System.out.print("กรุณาป้อนตัวเลข(-1 เพื่อหยุด): ");
        int number = scanner.nextInt();

        while (number != -1) {
            sum += number;
            count++;

            System.out.print("กรุณาป้อนตัวเลข(-1 เพื่อหยุด): ");
            number = scanner.nextInt();
        }

        if (count == 0) {
            System.out.println("ไม่มีข้อมูลตัวเลข");
        } else {
            double average = (double) sum / count;
            System.out.println("====ผลลัพธ์สถิติ====");
            System.out.println("จำนวนตัวเลข: " + count);
            System.out.println("ผลรวม: " + sum);
            System.out.println("ค่าเฉลี่ย: " + String.format("%.2f", average));
        }

        scanner.close();
    }
}
