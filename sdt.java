public class sdt {
    private String phoneNumber;
    private String errorMessage;

    public sdt(String phoneNumber, String errorMessage) {
        this.phoneNumber = phoneNumber;
        this.errorMessage = errorMessage;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}