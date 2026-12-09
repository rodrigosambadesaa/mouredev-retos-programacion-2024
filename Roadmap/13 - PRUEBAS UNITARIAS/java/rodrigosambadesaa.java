import java.util.List;
import java.util.Map;

public class rodrigosambadesaa {
    private static int sum(int left, int right) {
        return left + right;
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    private static void testSum() {
        assertTrue(sum(2, 3) == 5, "2 + 3 must equal 5");
        assertTrue(sum(-10, 4) == -6, "-10 + 4 must equal -6");
        assertTrue(sum(0, 0) == 0, "0 + 0 must equal 0");
    }

    private static void testProfile() {
        Map<String, Object> profile = Map.of(
            "name", "Rodrigo",
            "age", 32,
            "birth_date", "1994-10-14",
            "programming_languages", List.of("C", "C#", "Java")
        );
        String[] fields = {"name", "age", "birth_date", "programming_languages"};
        for (String field : fields) assertTrue(profile.containsKey(field), "Missing field: " + field);
        assertTrue(profile.get("name").equals("Rodrigo"), "Unexpected name");
        assertTrue(profile.get("age").equals(32), "Unexpected age");
        assertTrue(profile.get("birth_date").equals("1994-10-14"), "Unexpected birth date");
        assertTrue(((List<?>) profile.get("programming_languages")).size() == 3, "Unexpected languages");
    }

    public static void main(String[] args) {
        testSum();
        testProfile();
        System.out.println("All tests passed");
    }
}