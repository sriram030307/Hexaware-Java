public class RefundValidator {
    public boolean isValid(double capturedAmount, double requestedRefund) {
        return capturedAmount > 0 && requestedRefund > 0 && requestedRefund <= capturedAmount;
    }
}
