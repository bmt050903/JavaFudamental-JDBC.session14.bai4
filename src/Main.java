import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> validPhones = new ArrayList<>();
        ArrayList<String> invalidPhones = new ArrayList<>();

        System.out.println("Nhập danh sách số điện thoại:");
        String input = sc.nextLine();

        String[] phones = input.split(",");

        for (String phone : phones) {
            phone = phone.trim();

            try {
                PhoneValidator.validatePhoneNumber(phone);
                validPhones.add(phone);
            } catch (InvalidPhoneNumberLengthException e) {
                invalidPhones.add(phone + " : " + e.getMessage()
                );
            }
        }

        System.out.println("Số điện thoại hợp lệ:");
        for (String phone : validPhones) {
            System.out.println("- " + phone);
        }

        System.out.println("Số điện thoại không hợp lệ:");
        for (String phone : invalidPhones) {
            System.out.println("- " + phone);
        }
    }
}