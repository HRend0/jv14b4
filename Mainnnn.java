import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Mainnnn {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Nhập vào chuỗi các số điện thoại (ngăn cách bằng dấu phẩy):");
        String input = scanner.nextLine();

        String[] rawPhoneNumbers = input.split(",");

        List<String> validList = new ArrayList<>();
        List<sdt> invalidList = new ArrayList<>();

        for (String phone : rawPhoneNumbers) {
            String trimmedPhone = phone.trim();

            try {
                InvalidPhoneNumberLengthException.validatePhoneNumber(trimmedPhone);
                validList.add(trimmedPhone);
            } catch (InvalidPhoneNumberLengthException e) {
                invalidList.add(new sdt(trimmedPhone, e.getMessage()));
            }
        }

        System.out.println("\nSố điện thoại hợp lệ:");
        if (validList.isEmpty()) {
            System.out.println("- (Không có)");
        } else {
            for (String validPhone : validList) {
                System.out.println("- " + validPhone);
            }
        }

        System.out.println("Số điện thoại không hợp lệ:");
        if (invalidList.isEmpty()) {
            System.out.println("- (Không có)");
        } else {
            for (sdt record : invalidList) {
                System.out.println("- " + record.getPhoneNumber() + ": " + record.getErrorMessage());
            }
        }

        scanner.close();
    }
}