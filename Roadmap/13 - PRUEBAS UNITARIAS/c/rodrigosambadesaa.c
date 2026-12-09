#include <assert.h>
#include <stdio.h>
#include <string.h>

static int sum(int left, int right) {
    return left + right;
}

typedef struct {
    const char *name;
    int age;
    const char *birth_date;
    const char *programming_languages[3];
    size_t programming_language_count;
} Profile;

static void test_sum(void) {
    assert(sum(2, 3) == 5);
    assert(sum(-10, 4) == -6);
    assert(sum(0, 0) == 0);
}

static void test_profile(void) {
    const Profile profile = {
        "Rodrigo", 32, "1994-10-14", {"C", "C#", "Java"}, 3
    };

    assert(profile.name != NULL);
    assert(profile.birth_date != NULL);
    assert(profile.programming_languages != NULL);
    assert(profile.age == 32);
    assert(strcmp(profile.name, "Rodrigo") == 0);
    assert(strcmp(profile.birth_date, "1994-10-14") == 0);
    assert(profile.programming_language_count == 3);
    assert(strcmp(profile.programming_languages[0], "C") == 0);
}

int main(void) {
    test_sum();
    test_profile();
    puts("All tests passed");
    return 0;
}