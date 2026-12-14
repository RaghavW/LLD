package services.rules;

public class Violation {
    // why final??
    private final String message;

    public Violation(String message) {
        this.message = message;
    }

    public Violation of(String message) {
        return new Violation(message);
    }

    public String getMessage() {
        return message;
    }
}
