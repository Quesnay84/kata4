package software.ulpgc.katas.domain;

public class InvalidRequestException extends RuntimeException {
    public InvalidRequestException(String m) {
        super(m);
    }
}
