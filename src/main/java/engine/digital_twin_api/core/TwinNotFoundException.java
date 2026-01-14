package engine.digital_twin_api.core;

public class TwinNotFoundException extends RuntimeException {

    public TwinNotFoundException(String message) {
        super(message);
    }
}
