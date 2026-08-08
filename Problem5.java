import java.util.Scanner;

public class Problem5 {

    public static String normalizeReference(String raw) {
        raw = raw.trim();

        if (raw.length() >= 3) {
            raw = raw.substring(0, 3).toUpperCase() + raw.substring(3);
        }

        return raw;
    }

    public static String validateAndFormat(String reference) {

        if (reference.length() != 14)
            return "Invalid: wrong length";

        for (int i = 0; i < 3; i++) {
            if (!Character.isLetter(reference.charAt(i)))
                return "Invalid: bank code must be 3 letters";
        }

        for (int i = 3; i < 14; i++) {
            if (!Character.isDigit(reference.charAt(i)))
                return "Invalid: body must contain only digits";
        }

        String date = reference.substring(3, 5) + "/" +
                      reference.substring(5, 7) + "/" +
                      reference.substring(7, 9);

        String seq = reference.substring(9);

        StringBuilder sb = new StringBuilder();
        sb.append("[");
        sb.append(reference.substring(0, 3));
        sb.append("] DATE: ");
        sb.append(date);
        sb.append(" | SEQ: ");
        sb.append(seq);

        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter reference: ");
        String raw = sc.nextLine();

        String ref = normalizeReference(raw);

        System.out.println(validateAndFormat(ref));
    }
}