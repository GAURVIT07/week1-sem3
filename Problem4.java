public class Problem4 {
    public static void analyzeInventory(int[] sectionA, int[] sectionB) {
        int sumA = 0, sumB = 0;
        for (int val : sectionA) sumA += val;
        for (int val : sectionB) sumB += val;

        String status = (sumA == sumB) ? "Balanced" : "Not Balanced";

        int maxVal = sectionA[0];
        String maxLocation = "Section A, Item 1";
        
        for (int i = 0; i < sectionA.length; i++) {
            if (sectionA[i] > maxVal) {
                maxVal = sectionA[i];
                maxLocation = "Section A, Item " + (i + 1);
            }
        }
        for (int i = 0; i < sectionB.length; i++) {
            if (sectionB[i] > maxVal) {
                maxVal = sectionB[i];
                maxLocation = "Section B, Item " + (i + 1);
            }
        }

        System.out.printf("Section A Total: %d | Section B Total: %d | Status: %s | Highest Quantity: %d (%s)\n",
                sumA, sumB, status, maxVal, maxLocation);
    }

    public static void main(String[] args) {
        analyzeInventory(new int[]{20, 15, 30}, new int[]{25, 10, 30});
    }
}