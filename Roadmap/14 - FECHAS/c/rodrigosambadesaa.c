#include <stdio.h>
#include <time.h>
static int elapsed_years(struct tm current, struct tm birth) {
    int years = current.tm_year - birth.tm_year;
    if (current.tm_mon < birth.tm_mon || (current.tm_mon == birth.tm_mon && current.tm_mday < birth.tm_mday)) years--;
    return years;
}
int main(void) {
    time_t now = time(NULL);
    struct tm current = *localtime(&now);
    struct tm birth = {0};
    birth.tm_year = 1994 - 1900; birth.tm_mon = 9; birth.tm_mday = 14; birth.tm_hour = 12;
    printf("Years elapsed: %d
", elapsed_years(current, birth));
    printf("DD/MM/YYYY: %02d/%02d/%04d
", birth.tm_mday, birth.tm_mon + 1, birth.tm_year + 1900);
    printf("YYYY-MM-DD: %04d-%02d-%02d
", birth.tm_year + 1900, birth.tm_mon + 1, birth.tm_mday);
    printf("Time: %02d:%02d:%02d
", birth.tm_hour, birth.tm_min, birth.tm_sec);
    printf("Year: %d
Day of year: %d
Weekday: %d
", birth.tm_year + 1900, birth.tm_yday + 1, birth.tm_wday);
    printf("Unix timestamp: %lld
", (long long)mktime(&birth));
    printf("ISO-like: %04d/%02d/%02d %02d:%02d:%02d
", birth.tm_year + 1900, birth.tm_mon + 1, birth.tm_mday, birth.tm_hour, birth.tm_min, birth.tm_sec);
    return 0;
}