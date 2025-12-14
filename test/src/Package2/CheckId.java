package Package2;



public class CheckId {

    public static Pair convert(String value) {
        if (value == null || value.isEmpty()) {
            return new Pair(null, null);
        }

        String first = value.substring(0, 1);
        String rest = value.substring(1);

        // Check if first is one of "A", "B", or "C"
        if (!first.equals("A") && !first.equals("B") && !first.equals("C")) {
            return new Pair(null, null);
        }

        try {
            Integer.parseInt(rest);
            return new Pair(first, rest);
        } catch (NumberFormatException e) {
            return new Pair(null, null);
        }
    }
}