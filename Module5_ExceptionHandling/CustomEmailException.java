class InvalidEmailException extends Exception {
    InvalidEmailException(String msg) {
        super(msg);
    }
}

public class TestEmail {
    public static void main(String[] args) throws Exception {
        String email = "testgmail.com";
        if (!email.contains("@"))
            throw new InvalidEmailException("Invalid Email!");
    }
}