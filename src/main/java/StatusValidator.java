public class StatusValidator {

    // Checks whether a user account is allowed to move from one status to another.
    // For now the only valid transition is PENDING -> ACTIVE (an admin approving a user).
    public boolean isValidTransition(String from, String to) {
        if (from == null || to == null) {
            return false;
        }
        return from.equals("PENDING") && to.equals("ACTIVE");
    }
}
