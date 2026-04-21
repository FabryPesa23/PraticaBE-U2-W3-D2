package fabriziopesaresi.ProgettoBE_U2_S2.exceptions;

public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException(String message) {
        super(message);
    }
}
