package kg.nurtelecom.util.reflect.annotation;

public class NotAnnotatedException extends RuntimeException {
    public NotAnnotatedException(String s, IllegalAccessException e) {
        super(s, e);
    }

    public NotAnnotatedException(String s) {
        super(s);
    }
}
