public class Problem2 {

    public static void checkTypingAccuracy(String original, String typed) {
        int matched = 0;
        int total = original.length();
        int firstMismatch = -1;

        for (int i = 0; i < total; i++) {
            if (i < typed.length() && original.charAt(i) == typed.charAt(i)) {
                matched++;
            } else {
                if (firstMismatch == -1) {
                    firstMismatch = i + 1;
                }
            }
        }

        double accuracy = ((double) matched / total) * 100;

        if (firstMismatch == -1) {
            System.out.printf("Matched: %d/%d | Accuracy: %.2f%% | No Mismatches\n", 
                matched, total, accuracy);
        } else {
            char origChar = original.charAt(firstMismatch - 1);
            char typedChar = (firstMismatch - 1 < typed.length()) ? typed.charAt(firstMismatch - 1) : ' ';
            System.out.printf("Matched: %d/%d | Accuracy: %.2f%% | First Mismatch at position %d ('%c' vs '%c')\n", 
                matched, total, accuracy, firstMismatch, origChar, typedChar);
        }
    }

    public static void main(String[] args) {
        checkTypingAccuracy("hello world", "hello worlt");
        checkTypingAccuracy("coding", "coding");
    }
}