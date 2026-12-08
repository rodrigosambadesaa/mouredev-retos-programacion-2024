class rodrigosambadesaa {
    static boolean isPalindrome(String text) {
        String normalized = text.replaceAll("[^\\p{Alnum}]", "").toLowerCase();
        return normalized.contentEquals(new StringBuilder(normalized).reverse());
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("Anita lava la tina"));
    }
}