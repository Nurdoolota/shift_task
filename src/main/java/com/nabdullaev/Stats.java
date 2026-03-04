package com.nabdullaev;

public class Stats {
    long   integers = 0;
    double floats   = 0;
    long   strings  = 0;

    // числа
    Long    minInt = null, maxInt = null;
    Double  minFloat = null, maxFloat = null;
    long    sumInt = 0;
    double  sumFloat = 0;

    Integer minLength = null, maxLength = null;

    public void recordInt(long n) {
        integers++;
        if (minInt == null || n < minInt) minInt = n;
        if (maxInt == null || n > maxInt) maxInt = n;
        sumInt += n;
    }

    public void recordFloat(double d) {
        floats++;
        if (minFloat == null || d < minFloat) minFloat = d;
        if (maxFloat == null || d > maxFloat) maxFloat = d;
        sumFloat += d;
    }

    public void recordString(String s) {
        strings++;
        int len = s.length();
        if (minLength == null || len < minLength) minLength = len;
        if (maxLength == null || len > maxLength) maxLength = len;
    }

    public void print(boolean shortMode, boolean fullMode) {
        if (shortMode || fullMode) {
            System.out.printf("integers: %d\n", integers);
            System.out.printf("floats: %d\n", (long) floats);
            System.out.printf("strings: %d\n", (long) strings);

            if (fullMode) {
                if (integers > 0) {
                    System.out.printf("Integers: min=%d, max=%d, sum=%d, avg=%.2f%n",
                            minInt, maxInt, sumInt, (double) sumInt / integers);
                }
                if (floats > 0) {
                    System.out.printf("Floats: min=%.10g, max=%.10g, sum=%.10g, avg=%.10g%n",
                            minFloat, maxFloat, sumFloat, sumFloat / floats);
                }
                if (strings > 0) {
                    System.out.printf("Strings: min_length=%d, max_length=%d%n",
                            minLength, maxLength);
                }
            }
        }
    }
}
