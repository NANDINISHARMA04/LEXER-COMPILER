import java.util.*;

public class Lexer {


    //keywords
    static Set<String> keywords = new HashSet<>(Arrays.asList(
            "int", "if", "while", "return", "else", "float", "char", "void"
    ));

    // operators
    static Set<String> operators = new HashSet<>(Arrays.asList(
            "+", "-", "*", "/", "=", "==", "+=", "-=", "*=", "/=",
            ">", "<", ">=", "<=", "!", "!=", ";", "(", ")", "{", "}"
    ));

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter source code:");

        String code = scanner.nextLine();

        tokenize(code);
    }

    public static void tokenize(String code) {
        int i = 0;
        int length = code.length();

        while (i < length) {

            // Skip whitespace
            if (Character.isWhitespace(code.charAt(i))) {
                i++;
                continue;
            }

            // Handle comments (// style)
            if (i + 1 < length && code.charAt(i) == '/' && code.charAt(i + 1) == '/') {
                break; // Ignore rest of line
            }

            // Handle identifiers and keywords
            if (Character.isLetter(code.charAt(i)) || code.charAt(i) == '_') {
                int start = i;

                while (i < length && 
                       (Character.isLetterOrDigit(code.charAt(i)) || code.charAt(i) == '_')) {
                    i++;
                }

                String word = code.substring(start, i);

                if (keywords.contains(word)) {
                    System.out.println("Token: " + word + " -> KEYWORD");
                } else {
                    System.out.println("Token: " + word + " -> IDENTIFIER");
                }

                continue;
            }

            // Handle numbers
            if (Character.isDigit(code.charAt(i))) {
                int start = i;

                while (i < length && Character.isDigit(code.charAt(i))) {
                    i++;
                }

                String number = code.substring(start, i);
                System.out.println("Token: " + number + " -> NUMBER");
                continue;
            }

            // Handle multi-character operators
            if (i + 1 < length) {
                String twoCharOp = code.substring(i, i + 2);
                if (operators.contains(twoCharOp)) {
                    System.out.println("Token: " + twoCharOp + " -> OPERATOR");
                    i += 2;
                    continue;
                }
            }

            // Handle single-character operators
            String oneCharOp = String.valueOf(code.charAt(i));
            if (operators.contains(oneCharOp)) {
                System.out.println("Token: " + oneCharOp + " -> OPERATOR");
                i++;
                continue;
            }

            // Unknown character
            System.out.println("Token: " + code.charAt(i) + " -> UNKNOWN");
            i++;
        }
    }
}
