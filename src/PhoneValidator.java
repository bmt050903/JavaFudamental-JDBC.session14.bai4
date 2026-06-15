public class PhoneValidator {

    public static void validatePhoneNumber(String phone)
            throws InvalidPhoneNumberLengthException {

        if (phone.contains(" ")) {
            throw new InvalidPhoneNumberLengthException("Không được chứa khoảng trắng");
        }

        if (!phone.matches("\\d+")) {
            throw new InvalidPhoneNumberLengthException("Chứa ký tự không hợp lệ");
        }

        if (phone.length() != 10) {
            throw new InvalidPhoneNumberLengthException("Sai độ dài");
        }
    }

}